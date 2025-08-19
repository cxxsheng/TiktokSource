package com.ss.android.ugc.aweme.sharefeed.quick.presenter;

import X.AbstractC1066610dkm;
import X.C1088170eJY;
import Y.ACListenerS16S0200000_2;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelItem;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinReplaceTaskData;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class IMItem extends ShareChannelItem {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "IMItem";
    }

    @Override // com.ss.android.ugc.aweme.sharer.panelmodel.base.ChannelItem
    public final AbstractC1066610dkm LJIJ() {
        return new C1088170eJY() { // from class: X.0eJX
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v46, types: [T, android.view.View] */
            /* JADX WARN: Type inference failed for: r0v81, types: [T, kotlin.Unit] */
            @Override // X.AbstractC1088120eJT
            public final boolean k0(ShareChannelModel channelModel, InterfaceC1428105bg callBack) throws Throwable {
                C1HEQ icon;
                String strLIZJ;
                C1104980ekf c1104980ekfLJ;
                C1104430ejm c1104430ejmLJ;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                Intrinsics.checkNotNullParameter(channelModel, "channelModel");
                Intrinsics.checkNotNullParameter(callBack, "callBack");
                C1088220eJd c1088220eJd = new C1088220eJd();
                int iLJIIIIZZ = Z().LJIIIIZZ();
                c1088220eJd.LIZ = iLJIIIIZZ;
                if (iLJIIIIZZ == ChannelUiKey.LANDSCAPE_UI_TYPE.getKey()) {
                    icon = channelModel.getIcon();
                } else if (iLJIIIIZZ == ChannelUiKey.COMMON_FULL_TYPE.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_V2.getKey()) {
                    icon = channelModel.LJJI();
                } else if (iLJIIIIZZ == ChannelUiKey.SMART_CIRCLE_DUX_TYPE.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_GRAY_TYPE_56.getKey() || iLJIIIIZZ == ChannelUiKey.COMMON_GRAY_32_TYPE_56.getKey()) {
                    icon = channelModel.LIZLLL();
                } else if (iLJIIIIZZ == ChannelUiKey.COMMON_HOR_TYPE_56.getKey()) {
                    icon = channelModel.LJIJ();
                } else if (iLJIIIIZZ == ChannelUiKey.COMMON_FILLED_TYPE_56.getKey()) {
                    icon = channelModel.LJIJJ();
                } else {
                    icon = channelModel.getIcon();
                }
                c1088220eJd.LJ = icon;
                c1088220eJd.LJFF = channelModel.LJIJJLI();
                Z().getClass();
                c1088220eJd.LIZJ = false;
                c1088220eJd.LIZLLL = true;
                VisualMode visualModeLJIIL = Z().LJIIL();
                Intrinsics.checkNotNullParameter(visualModeLJIIL, "<set-?>");
                c1088220eJd.LIZIZ = visualModeLJIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("uiModel.dialogMode: ");
                sb.append(c1088220eJd.LIZ);
                IMLog.i("ShareCoinIMPresenter", StringBuilderCache.release(sb));
                if (c1088220eJd.LIZ == ChannelUiKey.COMMON_HOR_TYPE.getKey()) {
                    View view = getView();
                    C0CZB c0czbLJII = Z().LJII();
                    boolean z = a0().c;
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(view.getContext());
                    Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) view;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d33a6, viewGroup, true);
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x05);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(objectRef, (C1084470eDa) callBack, 1040));
                    C1HEP c1hep = new C1HEP(c0czbLJII);
                    C10786043p.LIZ(view, (View) objectRef.element);
                    c1hep.LIZIZ = (RemoteImageView) objectRef.element;
                    C1HEQ c1heq = c1088220eJd.LJ;
                    if (c1heq != null) {
                        c1hep.LIZ(c1heq, c1088220eJd.LIZIZ);
                    }
                    if (c1088220eJd.LIZLLL) {
                        viewGroup.setAlpha(1.0f);
                    } else {
                        viewGroup.setAlpha(0.34f);
                    }
                    if (c1088220eJd.LIZJ && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x06)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                    }
                    IMLog.i("ShareCoinIMPresenter", "the surface gold cover get");
                    ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
                    if (iCoinShareManagerServiceLJJIJLIJ != null) {
                        if (iCoinShareManagerServiceLJJIJLIJ.LIZ()) {
                            IMLog.i("ShareCoinIMPresenter", "the surface gold cover show");
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x04);
                            if (textView != null) {
                                textView.setVisibility(0);
                                CoinReplaceTaskData coinReplaceTaskDataLIZJ = iCoinShareManagerServiceLJJIJLIJ.LIZJ();
                                if (coinReplaceTaskDataLIZJ == null || (c1104980ekfLJ = coinReplaceTaskDataLIZJ.LJ()) == null || (c1104430ejmLJ = c1104980ekfLJ.LJ()) == null || (strLIZJ = c1104430ejmLJ.LIZJ()) == null) {
                                    strLIZJ = "得金币";
                                }
                                textView.setText(strLIZJ);
                            }
                            Drawable drawableLJJIJIL = iCoinShareManagerServiceLJJIJLIJ.LJJIJIL();
                            if (drawableLJJIJIL != null) {
                                if (textView != null) {
                                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                                    textView.setBackground(drawableLJJIJIL);
                                }
                            } else if (textView != null) {
                                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DF590C"));
                            }
                            iCoinShareManagerServiceLJJIJLIJ.LJIILJJIL();
                        } else {
                            iCoinShareManagerServiceLJJIJLIJ.LJIILJJIL();
                        }
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    C1087050eHk c1087050eHk = new C1087050eHk(c0czbLJII);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x0__res_0x7f0a9cc2);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
                    TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    C1085200eEl c1085200eEl = c1088220eJd.LJFF;
                    if (c1085200eEl != null) {
                        c1087050eHk.LIZ(c1085200eEl, textView2);
                    }
                    if (z) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                        if (C20647415k5.LIZIZ.enableElderMode()) {
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                C20647315k4.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 97, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), false);
                            }
                            C20647315k4.LIZJ(textView2, Float.valueOf(18.0f));
                            C20647315k4.LIZLLL(textView2, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, false);
                        }
                    }
                    C1088970eKq c1088970eKq = C1088970eKq.LIZ;
                    List listListOf = CollectionsKt__CollectionsJVMKt.listOf(view);
                    String name = Button.class.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    c1088970eKq.LIZIZ(textView2, name, listListOf);
                } else if (!C1088140eJV.LIZIZ.LJII(getView(), c1088220eJd, Z().LJII(), callBack, a0().c)) {
                    return false;
                }
                return true;
            }
        };
    }

    public IMItem(int i) {
        super(i);
    }
}
