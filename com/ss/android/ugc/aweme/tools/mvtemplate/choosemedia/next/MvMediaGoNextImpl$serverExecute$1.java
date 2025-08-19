package com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next;

import X.C1G59;
import X.C433190Gry;
import X.InterfaceC708740RkL;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.mvtheme.MvNetFileBean;
import com.ss.android.ugc.aweme.mvtheme.MvSourceItemInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.TemplateMonitor;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class MvMediaGoNextImpl$serverExecute$1 implements InterfaceC708740RkL {
    public final /* synthetic */ MvMediaGoNextImpl LIZ;
    public final /* synthetic */ MvCreateVideoData LIZIZ;
    public final /* synthetic */ List<MvSourceItemInfo> LIZJ;

    @Override // X.InterfaceC708740RkL
    public final void LIZ(ArrayList<MvNetFileBean> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        C433190Gry c433190Gry = C433190Gry.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitRequest onSuccess result = ");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(result, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        C1G59.LJIILJJIL(c433190Gry, "MvMediaGoNextImpl", StringBuilderCache.release(sb));
        try {
            TerminalMonitor.monitorStatusRate("mv_net_success_rate", 0, new JSONObject());
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.mv.ne.mvn1", "moser1temsu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        MvMediaGoNextImpl mvMediaGoNextImpl = this.LIZ;
        MvCreateVideoData mvCreateVideoData = this.LIZIZ;
        Iterator<MvNetFileBean> it = result.iterator();
        while (it.hasNext()) {
            MvNetFileBean next = it.next();
            List<String> list = mvMediaGoNextImpl.b.p;
            if (list != null && list.contains(next.getAlgorithm()) && !StringsKt__StringsJVMKt.endsWith$default(next.getFilePath(), ".mp4", false, 2, null)) {
                mvCreateVideoData.photoToSave.add(next.getFilePath());
            }
            mvCreateVideoData.newMaskFileData.add(next);
        }
        List<MvNetFileBean> list2 = this.LIZ.q;
        MvCreateVideoData mvCreateVideoData2 = this.LIZIZ;
        ArrayList arrayList = (ArrayList) list2;
        arrayList.clear();
        ArrayList<MvNetFileBean> newMaskFileData = mvCreateVideoData2.newMaskFileData;
        Intrinsics.checkNotNullExpressionValue(newMaskFileData, "newMaskFileData");
        arrayList.addAll(newMaskFileData);
        this.LIZ.j.dismiss();
        this.LIZ.LIZJ(this.LIZIZ, this.LIZJ);
    }

    public MvMediaGoNextImpl$serverExecute$1(MvMediaGoNextImpl mvMediaGoNextImpl, MvCreateVideoData mvCreateVideoData, List<MvSourceItemInfo> list) {
        this.LIZ = mvMediaGoNextImpl;
        this.LIZIZ = mvCreateVideoData;
        this.LIZJ = list;
    }

    @Override // X.InterfaceC708740RkL
    public final void LIZIZ(ArrayList<MvNetFileBean> result, String message, int i, Throwable th) {
        String string;
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(message, "message");
        C433190Gry c433190Gry = C433190Gry.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitRequest onFailed,message = ");
        sb.append(message);
        sb.append(",stateCode = ");
        sb.append(i);
        sb.append(",throwable = ");
        sb.append(th);
        C1G59.LJII(c433190Gry, "MvMediaGoNextImpl", StringBuilderCache.release(sb));
        String strLJ = this.LIZ.b.LJ();
        MvCreateVideoData videoData = this.LIZIZ;
        Intrinsics.checkNotNullParameter(videoData, "videoData");
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mv_res_name", strLJ);
            jSONObject.put("status_code", i);
            jSONObject.put("mvID", videoData.mvId);
            jSONObject.put("pictureCount", videoData.getImageCount());
            if (th != null) {
                jSONObject.put(PushMessageHelper.ERROR_MESSAGE, th.toString());
            }
            TerminalMonitor.monitorStatusRate("mv_net_success_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.mv.ne.mvn1", "moser1temfai", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        TemplateMonitor templateMonitor = TemplateMonitor.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        MvMediaGoNextImpl mvMediaGoNextImpl = this.LIZ;
        long j = jCurrentTimeMillis - mvMediaGoNextImpl.g;
        ArrayList<MediaModel> arrayList = mvMediaGoNextImpl.i;
        String mvId = this.LIZIZ.mvId;
        Intrinsics.checkNotNullExpressionValue(mvId, "mvId");
        Bundle bundle = this.LIZ.n;
        if (bundle != null) {
            string = bundle.getString("mv_tab");
        } else {
            string = null;
        }
        templateMonitor.LJII(false, j, arrayList, mvId, string, Integer.valueOf(i), message);
        ((ArrayList) this.LIZ.q).addAll(result);
        this.LIZ.j.dismiss();
        if (message.length() > 0) {
            CreativeStyleToastFactory.LIZJ(this.LIZ.a, message);
        } else {
            FragmentActivity fragmentActivity = this.LIZ.a;
            CreativeStyleToastFactory.LIZJ(fragmentActivity, fragmentActivity.getResources().getString(R.string.__res_0x7f1100ca));
        }
        Function1<? super Boolean, Unit> function1 = this.LIZ.r;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }
}
