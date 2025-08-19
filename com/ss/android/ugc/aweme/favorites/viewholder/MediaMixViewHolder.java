package com.ss.android.ugc.aweme.favorites.viewholder;

import X.C094Z;
import X.C0XNL;
import X.C1698990uCk;
import X.C1HGI;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.jedi.arch.ISubscriber;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.ext.adapter.JediSimpleViewHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixListViewModel;
import com.ss.android.ugc.aweme.favorites.viewmodel.MediaMixState;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStatusStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.payment.mix.IMixPaymentTagService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.MixChargeStruct;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.ALambdaS41S0200100_33;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* loaded from: classes28.dex */
public final class MediaMixViewHolder extends JediSimpleViewHolder<MixStruct> {
    public int a;
    public final Lazy b;
    public Function1<? super View, Unit> c;

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder, com.bytedance.jedi.ext.adapter.JediViewHolder, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MediaMixViewHolder(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3303, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        KClass orCreateKotlinClass = Reflection.getOrCreateKotlinClass(MediaMixListViewModel.class);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(this, orCreateKotlinClass, orCreateKotlinClass, 85));
    }

    @Override // com.bytedance.jedi.ext.adapter.JediSimpleViewHolder
    public final void onBind(MixStruct mixStruct) throws Resources.NotFoundException {
        MixStatusStruct mixStatusStruct;
        int i;
        String uid;
        int i2;
        String string;
        long j;
        int i3;
        final MixStruct item = mixStruct;
        Intrinsics.checkNotNullParameter(item, "item");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fdv);
        Lazy lazy = ProfileDarkBgExp.LIZ;
        ProfileDarkBgExp.LIZJ(this.itemView);
        if (item.mixType == 7) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        final TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3xl_res_0x7f0ac215);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rfi);
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rf__res_0x7f0a7396);
        final DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rf8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rdp);
        MixStatusStruct mixStatusStruct2 = item.status;
        if ((mixStatusStruct2 != null && mixStatusStruct2.getStatus() == 4) || ((mixStatusStruct = item.status) != null && mixStatusStruct.getStatus() == 3)) {
            i = 1;
        } else {
            i = 0;
        }
        withState((JediViewModel) this.b.getValue(), AFLambdaS391S0000000_33.get$arr$(95));
        IMixPaymentTagService iMixPaymentTagServiceLIZIZ = C1698990uCk.LIZIZ();
        MixChargeStruct mixChargeStruct = item.chargeInfo;
        User user = item.author;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        iMixPaymentTagServiceLIZIZ.LJ(duxTextView, mixChargeStruct, uid, true);
        C1698990uCk.LIZJ().LIZ(duxTextView2, item);
        C1698990uCk.LIZJ().LIZJ(duxTextView, duxTextView2);
        ISubscriber.DefaultImpls.selectSubscribe$default(this, (JediViewModel) this.b.getValue(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolder.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((MediaMixState) obj).getLastSeenMix();
            }
        }, null, new ALambdaS970S0100000_33(item, 26), 2, null);
        if (item.mixType == 2) {
            h2(item, "show");
            Drawable drawable = ContextCompat.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f085805);
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
            }
            textView2.setCompoundDrawables(drawable, null, null, null);
        }
        textView2.setCompoundDrawablePadding((int) UIUtils.dip2Px(this.itemView.getContext(), 2.0f));
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.cover);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.yzo);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._49e_res_0x7f0aca41);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3xz_res_0x7f0ac223);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rdo);
        TextView textView4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.ob2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rdp);
        FrescoHelper.LJIIJJI(((MixStruct) getItem()).cover, remoteImageView);
        textView4.setText(((MixStruct) getItem()).mixName);
        View[] viewArr = {viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4};
        for (int i4 = 0; i4 < 2; i4++) {
            View view = viewArr[i4];
            if (view != null) {
                view.setVisibility(8);
            }
        }
        textView3.setVisibility(0);
        MixStruct mixStruct2 = (MixStruct) getItem();
        MixStatisStruct mixStatisStruct = mixStruct2.statis;
        if (mixStatisStruct == null) {
            string = "";
        } else {
            Resources resources = this.itemView.getResources();
            if (mixStruct2.mixType == 2) {
                i2 = R.string.__res_0x7f115788;
            } else {
                i2 = R.string.__res_0x7f115789;
            }
            string = resources.getString(i2, C1HGI.LIZ(mixStatisStruct.playVV), C1HGI.LIZ(mixStatisStruct.updatedToEpisode));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        textView3.setText(string);
        C094Z.LIZLLL(textView4, 15.0f, 1.15f, 1.3f);
        C094Z.LIZLLL(textView3, 13.0f, 1.15f, 1.3f);
        Drawable[] compoundDrawables = textView4.getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        Drawable drawable2 = (Drawable) ArraysKt___ArraysKt.firstOrNull(compoundDrawables);
        if (drawable2 != null) {
            Drawable drawableMutate = drawable2.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            if (C094Z.LIZ(drawableMutate, null, null, 15)) {
                textView4.setCompoundDrawables(drawableMutate, null, null, null);
            }
        }
        MixStatisStruct mixStatisStruct2 = item.statis;
        if (mixStatisStruct2 != null) {
            j = mixStatisStruct2.hasUpdatedEpisode;
        } else {
            j = 0;
        }
        Intrinsics.checkNotNull(duxTextView);
        if (ViewExtensionsKt.isVisibile(duxTextView)) {
            Intrinsics.areEqual(duxTextView.getText(), duxTextView.getContext().getString(R.string.__res_0x7f111b8d));
        }
        if (j > 0) {
            Intrinsics.checkNotNull(textView);
            i2((int) UIUtils.dip2Px(textView.getContext(), 16.0f), textView);
            textView.setVisibility(0);
            textView.setText(this.itemView.getResources().getString(R.string.__res_0x7f11578b, Long.valueOf(j)));
        } else {
            Intrinsics.checkNotNull(textView);
            i2((int) UIUtils.dip2Px(textView.getContext(), 0.0f), textView);
            duxTextView3.setVisibility(8);
            textView.setVisibility(4);
            textView.setText("");
        }
        C094Z.LIZLLL(textView, 10.0f, 1.15f, 1.3f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new View.OnClickListener() { // from class: X.04gb
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1203804gb.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1203804gb viewOnClickListenerC1203804gb, View view2) {
                String simpleName;
                viewOnClickListenerC1203804gb.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1203804gb.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediaMixViewHolder$onBind$4", "com_ss_android_ugc_aweme_favorites_viewholder_MediaMixViewHolder$onBind$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolder.onBind.5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, AnonymousClass5.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(AnonymousClass5 anonymousClass5, View view2) {
                String simpleName;
                MixStruct mixStruct3 = item;
                MixStatisStruct mixStatisStruct3 = mixStruct3.statis;
                long j2 = mixStruct3.watchedEpisode;
                if (mixStatisStruct3 != null) {
                    mixStatisStruct3.hasUpdatedEpisode = 0L;
                }
                MediaMixViewHolder mediaMixViewHolder = this;
                TextView textView5 = textView;
                Intrinsics.checkNotNull(textView5);
                mediaMixViewHolder.i2((int) UIUtils.dip2Px(textView.getContext(), 0.0f), textView5);
                textView.setVisibility(4);
                textView.setText("");
                duxTextView3.setVisibility(8);
                MediaMixViewHolder mediaMixViewHolder2 = this;
                mediaMixViewHolder2.withState((JediViewModel) mediaMixViewHolder2.b.getValue(), new ALambdaS41S0200100_33(this, item, j2, 0));
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fav1.vie.MediaMixViewHolder$onBind$5", "com_ss_android_ugc_aweme_favorites_viewholder_MediaMixViewHolder$onBind$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        MediaMixListViewModel mediaMixListViewModel = (MediaMixListViewModel) this.b.getValue();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (j > 0) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        linkedHashMap.put("if_hint", Integer.valueOf(i3));
        linkedHashMap.put("is_valid", Integer.valueOf(i ^ 1));
        mediaMixListViewModel.Yk1(item, linkedHashMap);
    }

    public final void i2(int i, View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginEnd(i);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(com.ss.android.ugc.aweme.feed.model.MixStruct r11, java.lang.String r12) {
        /*
            r10 = this;
            com.ss.android.ugc.aweme.account.service.IAccountService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.get()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = r0.userService()
            java.lang.String r1 = r0.getCurUserId()
            java.lang.String r3 = "livesdk_live_replay_compilation_entrance"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "user_id"
            r2.appendParam(r0, r1)
            com.ss.android.ugc.aweme.profile.model.User r0 = r11.author
            if (r0 == 0) goto L46
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r0 = r0.getUid()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L46
            java.lang.String r1 = "1"
        L2a:
            java.lang.String r0 = "is_anchor"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "action_type"
            r2.appendParam(r0, r12)
            java.util.Map r4 = r2.builder()
            java.lang.String r5 = "com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolder"
            java.lang.String r6 = "com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolder"
            java.lang.String r7 = "mobPlaybackEntrance"
            java.lang.String r8 = "(Lcom/ss/android/ugc/aweme/feed/model/MixStruct;Ljava/lang/String;)V"
            java.lang.String r9 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r3, r4, r5, r6, r7, r8, r9)
            return
        L46:
            java.lang.String r1 = "0"
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.favorites.viewholder.MediaMixViewHolder.h2(com.ss.android.ugc.aweme.feed.model.MixStruct, java.lang.String):void");
    }
}
