package com.ss.android.ugc.aweme.sticker.panel.defaultpanel.viewholder;

import X.C0RWT;
import X.C0XNL;
import X.C701110RVi;
import X.C709000Rkl;
import X.InterfaceC1825220xUL;
import X.InterfaceC700110RRm;
import X.InterfaceC700130RRo;
import X.InterfaceC708930Rke;
import X.ViewOnTouchListenerC1018903rs;
import android.animation.ObjectAnimator;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes9.dex */
public final class EffectLockStickerViewHolder extends BaseStickerViewHolder<Effect> implements View.OnClickListener {
    public final InterfaceC700130RRo a;
    public final InterfaceC708930Rke b;
    public InterfaceC1825220xUL<Effect> c;
    public InterfaceC700110RRm d;
    public ObjectAnimator e;
    public final SimpleDraweeView f;
    public final ImageView g;
    public final ImageView h;

    public final void h2() {
        ObjectAnimator objectAnimator = this.e;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.g.setRotation(0.0f);
        this.g.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f080721));
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            i2(this, view);
        } else {
            OperateMonitor.onClick(view, EffectLockStickerViewHolder.class.getName());
            i2(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void enableItemTouchScale(boolean z, float f) {
        if (z) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, new ViewOnTouchListenerC1018903rs(f, this.f));
        } else {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.itemView, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void bindDataActual(Effect effect, int i) {
        List<String> urlList;
        String str;
        Effect data = effect;
        Intrinsics.checkNotNullParameter(data, "data");
        this.h.setAlpha(0.0f);
        Iterator<String> it = data.getTags().iterator();
        while (true) {
            if (it.hasNext()) {
                if (it.next().contains(":1")) {
                    UrlModel iconUrl = data.getIconUrl();
                    if (iconUrl != null && (urlList = iconUrl.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                        this.f.setImageAlpha(128);
                        AVFrescoHelper.bindImage(this.f, str);
                    }
                }
            } else {
                this.f.setImageResource(R.drawable.__res_0x7f08317a);
                break;
            }
        }
        this.b.isTagUpdated(data, new IIsTagNeedUpdatedListener() { // from class: X.0RWS
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedNotUpdate() {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
            public final void onTagNeedUpdate() {
            }
        });
        this.itemView.setContentDescription(data.getName());
        int categoryPosition = getCategoryPosition();
        InterfaceC700110RRm interfaceC700110RRm = this.d;
        if (interfaceC700110RRm != null && interfaceC700110RRm.LLJLIL(categoryPosition, i, data)) {
            TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0RWR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.itemView.getParent() != null) {
                        this.a.itemView.performClick();
                    }
                }
            });
        }
    }

    public static void i2(EffectLockStickerViewHolder effectLockStickerViewHolder, View view) {
        String simpleName;
        int adapterPosition;
        Effect data = effectLockStickerViewHolder.getData();
        if (data != null && -1 != (adapterPosition = effectLockStickerViewHolder.getAdapterPosition())) {
            effectLockStickerViewHolder.c.requestSelectSticker(new C709000Rkl<>(data, adapterPosition, effectLockStickerViewHolder.getCategoryPosition(), false, false, false, null, null, new ALambdaS847S0100000_16(effectLockStickerViewHolder, 837), null, 760));
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(effectLockStickerViewHolder.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.defaultpanel.vie.EffectLockStickerViewHolder", "com_ss_android_ugc_aweme_sticker_panel_defaultpanel_viewholder_EffectLockStickerViewHolder_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.BaseStickerViewHolder
    public final void bindStateActual(Effect effect, CommonDataState state, Integer num) {
        String effectId;
        Effect data = effect;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(state, "state");
        String effectId2 = data.getEffectId();
        Effect data2 = getData();
        if (data2 != null) {
            effectId = data2.getEffectId();
        } else {
            effectId = null;
        }
        if (Intrinsics.areEqual(effectId2, effectId)) {
            int i = C0RWT.LIZ[state.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3 && i != 4) {
                    if (i == 5) {
                        this.g.setVisibility(0);
                        this.g.setImageDrawable(ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f080722));
                        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.g, "rotation", 0.0f, 360.0f);
                        objectAnimatorOfFloat.setDuration(800L);
                        objectAnimatorOfFloat.setRepeatMode(1);
                        objectAnimatorOfFloat.setRepeatCount(-1);
                        objectAnimatorOfFloat.start();
                        this.e = objectAnimatorOfFloat;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    h2();
                }
            } else {
                this.g.setVisibility(0);
            }
            if (C701110RVi.LJII(this.a, data)) {
                this.h.animate().alpha(1.0f).setDuration(150L).start();
            } else {
                this.h.animate().alpha(0.0f).setDuration(150L).start();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectLockStickerViewHolder(View itemView, InterfaceC700130RRo stickerDataManager, InterfaceC708930Rke tagHandler, InterfaceC1825220xUL viewModel) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = stickerDataManager;
        this.b = tagHandler;
        this.c = viewModel;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lm0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.f = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lm2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lmy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
