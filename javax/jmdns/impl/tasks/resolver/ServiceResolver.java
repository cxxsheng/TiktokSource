package javax.jmdns.impl.tasks.resolver;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import javax.jmdns.ServiceInfo;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.DNSQuestion;
import javax.jmdns.impl.DNSRecord;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.constants.DNSConstants;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;

/* loaded from: classes43.dex */
public class ServiceResolver extends DNSResolverTask {
    public CallbackRunnable _d_p;
    public final String _type;

    @Override // javax.jmdns.impl.tasks.resolver.DNSResolverTask
    public String description() {
        return "querying service";
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public String getName() {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceResolver(");
        if (getDns() != null) {
            name = getDns().getName();
        } else {
            name = "";
        }
        sb.append(name);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    @Override // javax.jmdns.impl.tasks.resolver.DNSResolverTask
    public DNSOutgoing addQuestions(DNSOutgoing dNSOutgoing) {
        return addQuestion(dNSOutgoing, DNSQuestion.newQuestion(this._type, DNSRecordType.TYPE_PTR, DNSRecordClass.CLASS_IN, false));
    }

    @Override // javax.jmdns.impl.tasks.resolver.DNSResolverTask
    public DNSOutgoing addAnswers(DNSOutgoing dNSOutgoing) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        for (ServiceInfo serviceInfo : getDns().getServices().values()) {
            dNSOutgoing = addAnswer(dNSOutgoing, new DNSRecord.Pointer(serviceInfo.getType(), DNSRecordClass.CLASS_IN, false, DNSConstants.DNS_TTL, serviceInfo.getQualifiedName()), jCurrentTimeMillis);
        }
        return dNSOutgoing;
    }

    public ServiceResolver(JmDNSImpl jmDNSImpl, String str) {
        super(jmDNSImpl);
        this._type = str;
    }
}
