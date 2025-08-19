package com.ss.android.ugc.aweme.share.qrcode;

import X.AbstractC1066610dkm;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.qrcode.QrAdapterChannelModel;
import com.ss.android.ugc.aweme.share.utils.ShareManager;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS600S0200000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class QrAdapterChannelItem extends ChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "QrAdapterChannelItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new AbstractC1066610dkm() { // from class: X.0eKp
            {
                ChannelKey channelKey = ChannelKey.f66default;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v4, types: [T, android.view.View] */
            @Override // X.AbstractC1066610dkm
            public final void T() throws Throwable {
                QrAdapterChannelModel qrAdapterChannelModel;
                ViewGroup viewGroup;
                QrAdapterChannelModel qrAdapterChannelModel2;
                if (Z().LJIIIIZZ() == 8) {
                    AbstractC1069140dor abstractC1069140dorZ = Z();
                    if ((abstractC1069140dorZ instanceof QrAdapterChannelModel) && (qrAdapterChannelModel2 = (QrAdapterChannelModel) abstractC1069140dorZ) != null) {
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getView().getContext());
                        View view = getView();
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d3398, (ViewGroup) view, true);
                        Ref.ObjectRef objectRef = new Ref.ObjectRef();
                        ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x05);
                        objectRef.element = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        if (simpleDraweeView != null) {
                            simpleDraweeView.setImageResource(qrAdapterChannelModel2.j.LJIIJ());
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new ACListenerS16S0200000_2(objectRef, this, 1037));
                        C10786043p.LIZ(getView(), (View) objectRef.element);
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.x0__res_0x7f0a9cc2);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        textView.setText(qrAdapterChannelModel2.j.label());
                        C1088970eKq c1088970eKq = C1088970eKq.LIZ;
                        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(getView());
                        String name = Button.class.getName();
                        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                        c1088970eKq.LIZIZ(textView, name, listListOf);
                        return;
                    }
                    return;
                }
                AbstractC1069140dor abstractC1069140dorZ2 = Z();
                if (!(abstractC1069140dorZ2 instanceof QrAdapterChannelModel) || (qrAdapterChannelModel = (QrAdapterChannelModel) abstractC1069140dorZ2) == null) {
                    return;
                }
                View view2 = getView();
                if (!(view2 instanceof ViewGroup) || (viewGroup = (ViewGroup) view2) == null) {
                    return;
                }
                C08LK c08lkLIZ = C08LK.LIZ(getQContext().activity(), qrAdapterChannelModel.j.label(), qrAdapterChannelModel.j.LJIIJ(), new ACListenerS40S0100000_2(this, 3857));
                C1088970eKq c1088970eKq2 = C1088970eKq.LIZ;
                Intrinsics.checkNotNull(c08lkLIZ);
                String strLabel = qrAdapterChannelModel.j.label();
                String name2 = Button.class.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                C1088970eKq.LIZ(c1088970eKq2, c08lkLIZ, strLabel, name2, null, 4);
                viewGroup.addView(c08lkLIZ);
            }

            @Override // X.AbstractC1066610dkm
            public final boolean X() {
                QrAdapterChannelModel qrAdapterChannelModel;
                MutableLiveData<Function2<Integer, Bitmap, Unit>> mutableLiveData;
                AbstractC1069140dor abstractC1069140dorZ = Z();
                Intrinsics.checkNotNull(abstractC1069140dorZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.share.qrcode.QrAdapterChannelModel");
                if (!((QrAdapterChannelModel) abstractC1069140dorZ).j.isInstalled(getQContext().context())) {
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(getQContext().context(), ShareManager.inst().getShareItem(Z().LJIIJ().getValue()).LIZ(getQContext().context()), (Drawable) null);
                    return false;
                }
                AbstractC1069140dor abstractC1069140dorZ2 = Z();
                if (!(abstractC1069140dorZ2 instanceof QrAdapterChannelModel) || (qrAdapterChannelModel = (QrAdapterChannelModel) abstractC1069140dorZ2) == null) {
                    return false;
                }
                C903920ZRj c903920ZRj = (C903920ZRj) C1065070diI.LIZ(a0(), C903920ZRj.class, null);
                if (c903920ZRj != null && (mutableLiveData = c903920ZRj.a) != null) {
                    mutableLiveData.setValue(new ALambdaS600S0200000_24(this, qrAdapterChannelModel, 14));
                    return true;
                }
                return true;
            }
        };
    }

    public QrAdapterChannelItem(int i) {
        super(-1);
    }
}
