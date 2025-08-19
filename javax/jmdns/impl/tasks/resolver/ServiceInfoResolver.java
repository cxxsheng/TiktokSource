package javax.jmdns.impl.tasks.resolver;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.Iterator;
import javax.jmdns.impl.DNSCache;
import javax.jmdns.impl.DNSEntry;
import javax.jmdns.impl.DNSOutgoing;
import javax.jmdns.impl.DNSQuestion;
import javax.jmdns.impl.DNSRecord;
import javax.jmdns.impl.JmDNSImpl;
import javax.jmdns.impl.ServiceInfoImpl;
import javax.jmdns.impl.constants.DNSRecordClass;
import javax.jmdns.impl.constants.DNSRecordType;

/* loaded from: classes43.dex */
public class ServiceInfoResolver extends DNSResolverTask {
    public CallbackRunnable _d_p;
    public final ServiceInfoImpl _info;

    @Override // java.util.TimerTask
    public boolean cancel() {
        boolean zCancel = super.cancel();
        if (!this._info.isPersistent()) {
            getDns().removeListener(this._info);
        }
        return zCancel;
    }

    @Override // javax.jmdns.impl.tasks.resolver.DNSResolverTask
    public String description() {
        String qualifiedName;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("querying service info: ");
        ServiceInfoImpl serviceInfoImpl = this._info;
        if (serviceInfoImpl != null) {
            qualifiedName = serviceInfoImpl.getQualifiedName();
        } else {
            qualifiedName = "null";
        }
        sb.append(qualifiedName);
        return StringBuilderCache.release(sb);
    }

    @Override // javax.jmdns.impl.tasks.DNSTask
    public String getName() {
        String name;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ServiceInfoResolver(");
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
    public DNSOutgoing addQuestions(DNSOutgoing dNSOutgoing) throws IOException {
        if (!this._info.hasData()) {
            String qualifiedName = this._info.getQualifiedName();
            DNSRecordType dNSRecordType = DNSRecordType.TYPE_SRV;
            DNSRecordClass dNSRecordClass = DNSRecordClass.CLASS_IN;
            DNSOutgoing dNSOutgoingAddQuestion = addQuestion(addQuestion(dNSOutgoing, DNSQuestion.newQuestion(qualifiedName, dNSRecordType, dNSRecordClass, false)), DNSQuestion.newQuestion(this._info.getQualifiedName(), DNSRecordType.TYPE_TXT, dNSRecordClass, false));
            if (this._info.getServer().length() > 0) {
                return addQuestion(addQuestion(dNSOutgoingAddQuestion, DNSQuestion.newQuestion(this._info.getServer(), DNSRecordType.TYPE_A, dNSRecordClass, false)), DNSQuestion.newQuestion(this._info.getServer(), DNSRecordType.TYPE_AAAA, dNSRecordClass, false));
            }
            return dNSOutgoingAddQuestion;
        }
        return dNSOutgoing;
    }

    @Override // javax.jmdns.impl.tasks.resolver.DNSResolverTask
    public DNSOutgoing addAnswers(DNSOutgoing dNSOutgoing) throws IOException {
        if (!this._info.hasData()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            DNSCache cache = getDns().getCache();
            String qualifiedName = this._info.getQualifiedName();
            DNSRecordType dNSRecordType = DNSRecordType.TYPE_SRV;
            DNSRecordClass dNSRecordClass = DNSRecordClass.CLASS_IN;
            dNSOutgoing = addAnswer(addAnswer(dNSOutgoing, (DNSRecord) cache.getDNSEntry(qualifiedName, dNSRecordType, dNSRecordClass), jCurrentTimeMillis), (DNSRecord) getDns().getCache().getDNSEntry(this._info.getQualifiedName(), DNSRecordType.TYPE_TXT, dNSRecordClass), jCurrentTimeMillis);
            if (this._info.getServer().length() > 0) {
                Iterator<? extends DNSEntry> it = getDns().getCache().getDNSEntryList(this._info.getServer(), DNSRecordType.TYPE_A, dNSRecordClass).iterator();
                while (it.hasNext()) {
                    dNSOutgoing = addAnswer(dNSOutgoing, (DNSRecord) it.next(), jCurrentTimeMillis);
                }
                Iterator<? extends DNSEntry> it2 = getDns().getCache().getDNSEntryList(this._info.getServer(), DNSRecordType.TYPE_AAAA, DNSRecordClass.CLASS_IN).iterator();
                while (it2.hasNext()) {
                    dNSOutgoing = addAnswer(dNSOutgoing, (DNSRecord) it2.next(), jCurrentTimeMillis);
                }
            }
        }
        return dNSOutgoing;
    }

    public ServiceInfoResolver(JmDNSImpl jmDNSImpl, ServiceInfoImpl serviceInfoImpl) {
        super(jmDNSImpl);
        this._info = serviceInfoImpl;
        serviceInfoImpl.setDns(getDns());
        getDns().addListener(serviceInfoImpl, DNSQuestion.newQuestion(serviceInfoImpl.getQualifiedName(), DNSRecordType.TYPE_ANY, DNSRecordClass.CLASS_IN, false));
    }
}
