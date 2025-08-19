package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.achievefriendavatar;

import X.C05I4;
import X.C1752410vau;
import Y.ACListenerS46S0200000_34;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS12S0202000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class SayHelloCellUI extends AbsCellUI<SayHelloState> {
    public List<? extends Emoji> preEmojis = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.l_j_res_0x7f0a5291;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        SayHelloCellLogical sayHelloCellLogical;
        super.onAttachedToWindow();
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (sayHelloCellLogical = (SayHelloCellLogical) cellInteractLIZ.LJIJI(SayHelloCellLogical.class)) != null) {
            sayHelloCellLogical.reportEmojiExpose();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d196f, itemView, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SayHelloState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SayHelloState state, int i, List<? extends Object> payloads) {
        View view;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (state.getVisible()) {
            int i2 = 0;
            getMMyView().setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.kmz)).setText(state.getHelloTips());
            List<Emoji> emoji = state.getEmoji();
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getMMyView(), R.id.hl4);
            if (viewGroup.getChildCount() < emoji.size()) {
                Context context = getMMyView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int iLJI = ZoomUtils.LJI(context, 14);
                int size = emoji.size() - viewGroup.getChildCount();
                for (int i3 = 0; i3 < size; i3++) {
                    RemoteImageView remoteImageView = new RemoteImageView(getMMyView().getContext());
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
                    layoutParams.leftMargin = iLJI;
                    layoutParams.rightMargin = iLJI;
                    viewGroup.addView(remoteImageView, layoutParams);
                }
            } else if (viewGroup.getChildCount() > emoji.size()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViews(viewGroup, emoji.size(), viewGroup.getChildCount() - emoji.size());
            }
            if (!Intrinsics.areEqual(this.preEmojis, emoji)) {
                this.preEmojis = emoji;
                Context context2 = getMMyView().getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                int iLJI2 = ZoomUtils.LJI(context2, 58);
                Intrinsics.checkNotNull(viewGroup);
                for (Object obj : ViewExtensionKt.LIZ(viewGroup)) {
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    View view2 = (View) obj;
                    Emoji emoji2 = (Emoji) CollectionsKt___CollectionsKt.getOrNull(emoji, i2);
                    if (view2 instanceof RemoteImageView) {
                        view = view2;
                    } else {
                        view = null;
                    }
                    if (emoji2 != null && view != null) {
                        try {
                            objCreateFailure = Float.valueOf(iLJI2 * (emoji2.getWidth() / emoji2.getHeight()));
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.achievefriendavatar.SayHelloCellUI", "obista1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Integer numValueOf = Integer.valueOf(iLJI2);
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = numValueOf;
                        }
                        int iIntValue = ((Number) objCreateFailure).intValue();
                        ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                        layoutParams2.width = iIntValue;
                        layoutParams2.height = iLJI2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
                        C1752410vau.LIZIZ("mate_greeting", new ALambdaS12S0202000_34(view2, iLJI2, iIntValue, emoji2, 0));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS46S0200000_34(this, emoji2, 5));
                    }
                    i2 = i4;
                }
                return;
            }
            return;
        }
        getMMyView().setVisibility(8);
    }
}
