package com.ss.android.ugc.aweme.aigc.node;

import X.AbstractC417120GHb;
import X.AbstractC753930Tb2;
import X.C0GFO;
import X.C0R93;
import X.C0T42;
import X.C420070GSk;
import X.C420090GSm;
import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class SplitRequestResultTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C420090GSm b;
    public final C420070GSk c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) throws IOException {
        boolean z;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            return;
        }
        String strInvoke = this.b.LIZ.invoke();
        if (strInvoke.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.d);
            sb.append(" Failed, Invalid Input: ");
            sb.append(strInvoke);
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10006, new Throwable(StringBuilderCache.release(sb)));
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            File file = new File(strInvoke);
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[(int) file.length()];
            fileInputStream.read(bArr);
            String strEncodeToString = Base64.encodeToString(bArr, 2);
            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(...)");
            fileInputStream.close();
            if (strEncodeToString.length() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.d);
                sb2.append(" Failed, Invalid Params: binary is empty");
                ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10006, new Throwable(StringBuilderCache.release(sb2)));
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new SplitRequestResultTask$run$1(new AigcProcessRequest(C0GFO.LIZIZ(new AbstractC417120GHb() { // from class: X.0GHn
            }), Boolean.FALSE, this.b.LIZIZ.invoke(), CollectionsKt__CollectionsJVMKt.listOf(new AigcResource(Integer.valueOf(AigcMediaEnum.AigcMediaImage.getValue()), Integer.valueOf(AigcMediaMaterialEnum.AigcMediaMaterialByte.getValue()), (String) null, (UrlStruct) null, (UrlStruct) null, strEncodeToString, (String) null, (String) null)), null), this, jCurrentTimeMillis, nodeCallback, null), 3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aig.nod.spl60", "ru", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.d);
            sb3.append(" Failed, Input IO Error:  ");
            sb3.append(e.getMessage());
            ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-10006, new Throwable(StringBuilderCache.release(sb3)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SplitRequestResultTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C420090GSm input, C420070GSk output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "SplitRequestResultTask";
    }
}
