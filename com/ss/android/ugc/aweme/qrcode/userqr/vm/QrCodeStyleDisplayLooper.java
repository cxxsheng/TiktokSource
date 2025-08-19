package com.ss.android.ugc.aweme.qrcode.userqr.vm;

import X.C0LXS;
import X.C0LXU;
import X.C0LXV;
import X.C0LXX;
import Y.AConsumerS100S0100000_13;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.data.AiQRCodeStruct;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.experiments.EnableAigcQRExperiments;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes6.dex */
public final class QrCodeStyleDisplayLooper {
    public final MutableLiveData<C0LXX> LIZ = new MutableLiveData<>();
    public final CopyOnWriteArrayList<QRStyleModel> LIZIZ = new CopyOnWriteArrayList<>();
    public final boolean LIZJ = EnableAigcQRExperiments.LIZ();
    public boolean LIZLLL;

    public final QRStyleModel LIZ() {
        C0LXX value = this.LIZ.getValue();
        if (value != null) {
            return value.LIZ;
        }
        return null;
    }

    public final void LIZIZ() {
        AiQRCodeStruct aiQRCodeStruct;
        this.LIZIZ.clear();
        C0LXS c0lxsLIZJ = C0LXU.LIZJ();
        this.LIZIZ.addAll(QRStyleManager.LIZJ(c0lxsLIZJ));
        boolean z = false;
        if (this.LIZJ && StringsKt__StringsJVMKt.startsWith$default(C0LXU.LJ(), "aigc", false, 2, null) && (aiQRCodeStruct = c0lxsLIZJ.LIZ) != null) {
            CopyOnWriteArrayList<QRStyleModel> copyOnWriteArrayList = this.LIZIZ;
            QRStyleModel.Companion.getClass();
            copyOnWriteArrayList.add(C0LXV.LIZ(aiQRCodeStruct));
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadCacheModel, count=");
        sb.append(this.LIZIZ.size());
        sb.append(", hasAigc=");
        sb.append(z);
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
    }

    public final void LJ() {
        String strLJ = C0LXU.LJ();
        Iterator<QRStyleModel> it = this.LIZIZ.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getId(), strLJ)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int iMax = Math.max(0, i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selectByCache, style=");
        sb.append(strLJ);
        sb.append(", index=");
        sb.append(i);
        RelationLog.i("qr_log", StringBuilderCache.release(sb));
        LIZJ(this, iMax);
    }

    public final void LJFF() {
        int iMax;
        String id;
        Iterator<QRStyleModel> it = this.LIZIZ.iterator();
        boolean zIsAigc = false;
        int i = 0;
        while (true) {
            iMax = -1;
            if (it.hasNext()) {
                String id2 = it.next().getId();
                QRStyleModel qRStyleModelLIZ = LIZ();
                if (qRStyleModelLIZ != null) {
                    id = qRStyleModelLIZ.getId();
                } else {
                    id = null;
                }
                if (Intrinsics.areEqual(id2, id)) {
                    break;
                } else {
                    i++;
                }
            } else {
                i = -1;
                break;
            }
        }
        int i2 = i + 1;
        if (!this.LIZIZ.isEmpty()) {
            iMax = Math.max(0, i2 % this.LIZIZ.size());
        }
        QRStyleModel qRStyleModel = (QRStyleModel) CollectionsKt___CollectionsKt.getOrNull(this.LIZIZ, iMax);
        if (qRStyleModel != null) {
            this.LIZLLL = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switchNext, index=");
            sb.append(iMax);
            sb.append(", save style=");
            sb.append(qRStyleModel.getId());
            RelationLog.i("qr_log", StringBuilderCache.release(sb));
            QRStyleManager.LJ(qRStyleModel);
            QRStyleModel qRStyleModelLIZ2 = LIZ();
            if (qRStyleModelLIZ2 != null) {
                zIsAigc = qRStyleModelLIZ2.isAigc();
            }
            if (zIsAigc != qRStyleModel.isAigc()) {
                QRStyleManager.LIZ(qRStyleModel, "qr_page").subscribe(new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(192), 99), new AConsumerS100S0100000_13((Function1) AFLambdaS367S0000000_13.get$arr$(193), 99));
            }
        }
        LIZJ(this, iMax);
    }

    public final void LIZLLL(C0LXS myQR) {
        Intrinsics.checkNotNullParameter(myQR, "myQR");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new QrCodeStyleDisplayLooper$onNetDataLoaded$1(myQR, this, null), 2, null);
    }

    public static void LIZJ(QrCodeStyleDisplayLooper qrCodeStyleDisplayLooper, int i) {
        QRStyleModel qRStyleModel;
        UrlModel qRImgModel;
        QRStyleModel qRStyleModel2 = (QRStyleModel) CollectionsKt___CollectionsKt.getOrNull(qrCodeStyleDisplayLooper.LIZIZ, i);
        if (qRStyleModel2 != null) {
            C0LXX value = qrCodeStyleDisplayLooper.LIZ.getValue();
            if (value != null) {
                qRStyleModel = value.LIZ;
            } else {
                qRStyleModel = null;
            }
            C0LXX c0lxx = new C0LXX(qRStyleModel2);
            if (qRStyleModel != null && (qRImgModel = qRStyleModel2.getQRImgModel()) != null && qRImgModel.equals(qRStyleModel)) {
                c0lxx.LIZIZ = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("notifyStyleChange, styleName=");
            sb.append(qRStyleModel2.getId());
            sb.append(", qrChange=");
            sb.append(c0lxx.LIZIZ);
            sb.append(", styleChange=");
            sb.append(c0lxx.LIZJ);
            RelationLog.i("qr_log", StringBuilderCache.release(sb));
            qrCodeStyleDisplayLooper.LIZ.setValue(c0lxx);
        }
    }
}
