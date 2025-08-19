package com.ss.android.ugc.aweme.im.sdk.share.landscapepanel;

import X.AbstractC397190Fb0;
import X.C0XNL;
import X.C397990FcI;
import X.InterfaceC566740M4n;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.huawei.updatesdk.service.appmgr.bean.a;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS630S0200000_8;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SelectedMemberHeadListView extends LinearLayout implements InterfaceC566740M4n {
    public final View a;
    public final RecyclerView b;
    public boolean c;
    public final C397990FcI d;
    public AbstractC397190Fb0<?> e;
    public int f;

    public final int getSoftInputMode() {
        return this.f;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC566740M4n
    public Lifecycle getLifecycleCompat() {
        return new LifecycleRegistry(this);
    }

    public final void setListViewModel(AbstractC397190Fb0<?> abstractC397190Fb0) {
        this.e = abstractC397190Fb0;
    }

    public final void setSoftInputMode(int i) {
        this.f = i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.lan46.SelectedMemberHeadListView", "com_ss_android_ugc_aweme_im_sdk_share_landscapepanel_SelectedMemberHeadListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.0FcI, androidx.recyclerview.widget.RecyclerView$Adapter] */
    public SelectedMemberHeadListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewInflate = View.inflate(context, R.layout.__res_0x7f0d1b3d, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kkm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = recyclerView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040766});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.c = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        final boolean z = this.c;
        final ALambdaS920S0100000_36 aLambdaS920S0100000_36 = new ALambdaS920S0100000_36(this, 421);
        ?? r4 = new BaseSelectListAdapter<IMContact>(this, aLambdaS920S0100000_36, z) { // from class: X.0FcI
            public final boolean F;
            public final int G;
            public final Function3<? super Integer, ? super Integer, ? super View, Unit> H;

            @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
            public final Function3<Integer, Integer, View, Unit> LLLZ() {
                return this.H;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
            public final void LLLLZLLLI(AbstractC396590Fa2<IMContact> holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (i == getItemCount() - 1) {
                    marginLayoutParams.setMargins(this.G, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    marginLayoutParams.setMarginStart(this.G);
                } else {
                    marginLayoutParams.setMargins(0, marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    marginLayoutParams.setMarginStart(0);
                }
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter
            public final AbstractC396590Fa2 LLLZI(int i, final ViewGroup parent, LifecycleOwner owner) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(owner, "owner");
                final boolean z2 = this.F;
                return new AbstractC396590Fa2<IMContact>(parent, z2) { // from class: X.0FcJ
                    /* JADX WARN: Illegal instructions before constructor call */
                    {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1a25, parent, false);
                        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, false);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, new ACListenerS40S0100000_2(this, 2865));
                        if (z2) {
                            AvatarImageView avatarImageView = this.e;
                            ViewGroup.LayoutParams layoutParams = avatarImageView.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            layoutParams2.width = UExKt.LIZIZ(36);
                            layoutParams2.height = UExKt.LIZIZ(36);
                            layoutParams2.setMarginEnd(UExKt.LIZIZ(20));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(avatarImageView, layoutParams2);
                        }
                    }

                    @Override // X.AbstractC396590Fa2
                    public final void h2(int i2, Object obj, Object obj2) {
                        IMContact item = (IMContact) obj;
                        Intrinsics.checkNotNullParameter(item, "item");
                        AvatarImageView avatarImageView = this.e;
                        Intrinsics.checkNotNullExpressionValue(avatarImageView, "<get-mAvatarIv>(...)");
                        C1749930vWu.LJII(avatarImageView, item);
                        ImFrescoHelper.LIZ(this.e, item.getDisplayAvatar(), "SelectMemberViewHolder");
                    }
                };
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "owner");
                this.F = z;
                this.G = (int) UIUtils.dip2Px(C1740710vI2.LIZJ(), 16.0f);
                this.H = new ALambdaS630S0200000_8(this, (C397990FcI) aLambdaS920S0100000_36, (Function1<? super IMContact, Unit>) 8);
            }
        };
        this.d = r4;
        int screenWidth = UIUtils.getScreenWidth(context) - ((int) UIUtils.dip2Px(context, 95.0f));
        this.f = 48;
        FixedSizeLinearLayoutManager fixedSizeLinearLayoutManager = new FixedSizeLinearLayoutManager(context);
        fixedSizeLinearLayoutManager.a = screenWidth;
        recyclerView.setLayoutManager(fixedSizeLinearLayoutManager);
        recyclerView.setAdapter(r4);
        recyclerView.setHorizontalScrollBarEnabled(true);
        recyclerView.setScrollBarStyle(a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
        if (this.c) {
            IMViewExtKt.LIZIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kkn), UExKt.LIZIZ(56));
        }
    }
}
