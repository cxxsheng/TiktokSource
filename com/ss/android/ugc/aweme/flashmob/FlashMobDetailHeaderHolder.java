package com.ss.android.ugc.aweme.flashmob;

import X.C1112404Gp;
import X.C1214150hak;
import X.C1335420kkL;
import X.C1336290klk;
import X.C1337220knF;
import X.C1338200kop;
import X.C1501905na;
import X.C509340JrV;
import X.InterfaceC1335730kkq;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobCollectStatus;
import com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData;
import com.ss.android.ugc.aweme.platform.collect.base.CollectClient;
import com.ss.android.ugc.aweme.platform.collect.base.ICollectEventManager;
import com.ss.android.ugc.aweme.platform.collect.base.defaults.CollectEventManager;
import com.ss.android.ugc.aweme.sticker.flash.detail.FlashMobDetailViewModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes22.dex */
public final class FlashMobDetailHeaderHolder extends RecyclerView.ViewHolder implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final FlashMobDetailViewModel b;
    public final C1335420kkL c;
    public DmtTextView d;
    public DmtTextView e;
    public RecyclerView f;
    public C1338200kop g;
    public C1112404Gp h;
    public FlashMobDetailCommonData i;
    public final Lazy j;
    public final Lazy k;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        EventBusWrapper.register(this);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ((CollectClient) this.k.getValue()).LJIIIZ();
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void observeCollectEvent(C1336290klk event) {
        LiveData liveData;
        ICollectEventManager.CollectEventReason collectEventReason;
        LiveData liveData2;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!Intrinsics.areEqual(event.LIZ.id, this.c.id())) {
            if (!TextUtils.isEmpty(event.LIZ.text)) {
                String str2 = event.LIZ.text;
                FlashMobInfoStruct flashMobInfoStruct = this.c.LIZ;
                if (flashMobInfoStruct != null) {
                    str = flashMobInfoStruct.text;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str2, str)) {
                    return;
                }
            } else {
                return;
            }
        }
        boolean zLIZ = this.c.LIZ();
        boolean z = event.LIZIZ;
        if (zLIZ != z) {
            if (z) {
                FlashMobDetailViewModel flashMobDetailViewModel = this.b;
                if (flashMobDetailViewModel != null && (liveData2 = (LiveData) flashMobDetailViewModel.p.getValue()) != null) {
                    liveData2.setValue(FlashMobCollectStatus.COLLECTED);
                }
            } else {
                FlashMobDetailViewModel flashMobDetailViewModel2 = this.b;
                if (flashMobDetailViewModel2 != null && (liveData = (LiveData) flashMobDetailViewModel2.p.getValue()) != null) {
                    liveData.setValue(FlashMobCollectStatus.NOT_COLLECTED);
                }
            }
            CollectEventManager collectEventManager = (CollectEventManager) this.j.getValue();
            C1335420kkL c1335420kkL = this.c;
            if (event.LIZIZ) {
                collectEventReason = ICollectEventManager.CollectEventReason.COLLECT;
            } else {
                collectEventReason = ICollectEventManager.CollectEventReason.UN_COLLECT;
            }
            collectEventManager.LIZIZ(c1335420kkL, collectEventReason, "EventBus");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00ea A[PHI: r7
      0x00ea: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:50:0x00e8, B:48:0x00e5] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h2(java.lang.String r11, long r12, com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData r14) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.flashmob.FlashMobDetailHeaderHolder.h2(java.lang.String, long, com.ss.android.ugc.aweme.flashmob.detail.FlashMobDetailCommonData):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashMobDetailHeaderHolder(Context context, LifecycleOwner lifecycleOwner, FlashMobInfoStruct flashMobInfoStruct, FlashMobDetailViewModel flashMobDetailViewModel, InterfaceC1335730kkq callback) throws Resources.NotFoundException {
        Drawable drawableMutate;
        LiveData liveData;
        super(new LinearLayout(context));
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = lifecycleOwner;
        this.b = flashMobDetailViewModel;
        C1335420kkL c1335420kkL = new C1335420kkL(flashMobInfoStruct, FlashMobCollectStatus.DEFAULT, null, null, null, new HashMap(), null);
        this.c = c1335420kkL;
        View view = this.itemView;
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.LinearLayout");
        LinearLayout linearLayout = (LinearLayout) view;
        int iDp2px = UnitUtils.dp2px(4.0d);
        int iDp2px2 = UnitUtils.dp2px(5.0d);
        UnitUtils.dp2px(10.0d);
        int iDp2px3 = UnitUtils.dp2px(12.0d);
        int iDp2px4 = UnitUtils.dp2px(16.0d);
        UnitUtils.dp2px(24.0d);
        UnitUtils.dp2px(28.0d);
        int iDp2px5 = UnitUtils.dp2px(36.0d);
        UnitUtils.dp2px(44.0d);
        UnitUtils.dp2px(70.0d);
        UnitUtils.dp2px(88.0d);
        UnitUtils.dp2px(100.0d);
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(332));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 257));
        lifecycleOwner.getLifecycle().addObserver(this);
        linearLayout.setOrientation(1);
        Context context2 = linearLayout.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        LinearLayout linearLayout2 = new LinearLayout(context2);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(16);
        linearLayout2.setPadding(iDp2px3, iDp2px, iDp2px4, iDp2px4);
        View view2 = new View(context2);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iDp2px5, iDp2px5);
        layoutParams.setMargins(0, 0, iDp2px3, 0);
        layoutParams.gravity = 16;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        Drawable drawable = view2.getResources().getDrawable(R.drawable.__res_0x7f083340);
        if (drawable != null) {
            drawableMutate = drawable.mutate();
        } else {
            drawableMutate = null;
        }
        view2.setBackground(drawableMutate);
        linearLayout2.addView(view2);
        LinearLayout linearLayout3 = new LinearLayout(context2);
        linearLayout3.setOrientation(1);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setSize(1, iDp2px2);
        linearLayout3.setDividerDrawable(gradientDrawable);
        linearLayout3.setShowDividers(2);
        DmtTextView dmtTextView = new DmtTextView(context2);
        dmtTextView.setGravity(3);
        dmtTextView.setTextSize(20.0f);
        dmtTextView.setLineHeight(28);
        dmtTextView.setTypeface(Typeface.create("PingFangSC-Medium", 1));
        dmtTextView.setWidth(-2);
        C1214150hak.LJIIIZ(0.0f, dmtTextView);
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.TextPrimary));
        dmtTextView.setMaxLines(1);
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        this.d = dmtTextView;
        linearLayout3.addView(dmtTextView);
        DmtTextView dmtTextView2 = new DmtTextView(context2);
        dmtTextView2.setGravity(3);
        dmtTextView2.setTextSize(13.0f);
        dmtTextView2.setWidth(-2);
        dmtTextView2.setTypeface(Typeface.create("PingFangSC-Medium", 0));
        dmtTextView2.setLineHeight(18);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060187));
        C1214150hak.LJIIIIZZ(dmtTextView2, C1501905na.LIZIZ(-6));
        dmtTextView2.setMaxLines(1);
        dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
        this.e = dmtTextView2;
        linearLayout3.addView(dmtTextView2);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        layoutParams2.weight = 1.0f;
        layoutParams2.gravity = 3;
        linearLayout2.addView(linearLayout3, layoutParams2);
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_support_collection", 31744, false)) {
            C1112404Gp c1112404Gp = new C1112404Gp(context2);
            if (c1335420kkL.LIZ()) {
                c1112404Gp.LIZ();
            } else {
                c1112404Gp.LIZIZ();
            }
            this.h = c1112404Gp;
            linearLayout2.addView(c1112404Gp, new LinearLayout.LayoutParams(-2, -2));
        }
        linearLayout.addView(linearLayout2);
        PrefetchV2 prefetchV2 = PrefetchV2.INSTANCE;
        Uri.Builder builder = new Uri.Builder();
        SettingsManager settingsManager = SettingsManager.getInstance();
        FlashMobChallengeSettingsModel flashMobChallengeSettingsModel = C1337220knF.LIZ;
        FlashMobChallengeSettingsModel flashMobChallengeSettingsModel2 = (FlashMobChallengeSettingsModel) settingsManager.getValueSafely("studio_flash_mob_challenge_schema", FlashMobChallengeSettingsModel.class, flashMobChallengeSettingsModel);
        Uri uriBuild = builder.scheme((flashMobChallengeSettingsModel2 != null ? flashMobChallengeSettingsModel2 : flashMobChallengeSettingsModel).getSchemaChallenge()).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        prefetchV2.prefetchBySchemaUri(uriBuild, null, "default_bid");
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_panel_interest_show", 31744, false)) {
            RecyclerView recyclerView = new RecyclerView(context);
            this.f = recyclerView;
            this.g = new C1338200kop(CollectionsKt__CollectionsKt.emptyList());
            recyclerView.setNestedScrollingEnabled(false);
            recyclerView.setAdapter(this.g);
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            linearLayout.addView(recyclerView, new LinearLayout.LayoutParams(-1, -2));
        }
        if (flashMobDetailViewModel != null) {
            LiveData liveData2 = (LiveData) flashMobDetailViewModel.f12761m.getValue();
            if (liveData2 != null) {
                liveData2.observe(lifecycleOwner, new C509340JrV(new ALambdaS896S0100000_12(this, 349)));
            }
            LiveData liveData3 = (LiveData) flashMobDetailViewModel.o.getValue();
            if (liveData3 != null) {
                liveData3.observe(lifecycleOwner, new C509340JrV(new ALambdaS912S0100000_28(this, 139)));
            }
        }
        if (ABManager.getInstance().getBooleanValue(true, "flash_mob_support_collection", 31744, false) && flashMobDetailViewModel != null && (liveData = (LiveData) flashMobDetailViewModel.p.getValue()) != null) {
            liveData.observe(lifecycleOwner, new C509340JrV(new ALambdaS912S0100000_28(this, 140)));
        }
    }
}
