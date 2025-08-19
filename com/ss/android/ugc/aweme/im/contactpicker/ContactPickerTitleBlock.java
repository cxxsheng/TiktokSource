package com.ss.android.ugc.aweme.im.contactpicker;

import X.AbstractC1832320xfn;
import X.C390640FDf;
import X.C394640FSp;
import X.InterfaceC1359105Dm;
import X.InterfaceC375290Egm;
import X.InterfaceC390600FDb;
import X.InterfaceC390660FDh;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class ContactPickerTitleBlock extends AbstractC1832320xfn<ContactPickerTitleBlock> implements InterfaceC375290Egm, InterfaceC390600FDb {
    public final Lazy A;
    public final Lazy B;
    public ViewPropertyAnimator C;
    public DuxPopover D;
    public final List<InterfaceC390660FDh> s;

    /* renamed from: t, reason: collision with root package name */
    public final C390640FDf f10572t;
    public final MutableStateFlow<InterfaceC390660FDh> u;
    public final MutableStateFlow v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC375290Egm
    public final MutableStateFlow LIZ() {
        return this.v;
    }

    @Override // X.InterfaceC390600FDb
    public final Pair<Class<?>, Object> LJIIIZ() {
        return TuplesKt.to(InterfaceC375290Egm.class, this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final boolean LJJ() {
        Activity activity;
        C394640FSp c394640FSp = this.d;
        Context context = null;
        if (c394640FSp != null) {
            context = c394640FSp.LIZ;
        }
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            activity.finish();
            return true;
        }
        return true;
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onDestroy() {
        super.onDestroy();
        ViewPropertyAnimator viewPropertyAnimator = this.C;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
        }
        DuxPopover duxPopover = this.D;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // X.AbstractC1832320xfn, com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final void onCreate() {
        super.onCreate();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.B.getValue(), new ACListenerS40S0100000_2(this, 2549));
        Integer num = this.f10572t.LIZJ;
        if (num != null) {
            ((ImageView) this.B.getValue()).setImageDrawable(((View) this.B.getValue()).getContext().getDrawable(num.intValue()));
        }
        ((TextView) this.w.getValue()).setText(this.f10572t.LIZ);
        InterfaceC1359105Dm interfaceC1359105Dm = this.f10572t.LIZIZ;
        if (interfaceC1359105Dm != null) {
            ViewExtensionsKt.LJIIIIZZ((View) this.A.getValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.A.getValue(), new ACListenerS40S0100000_2(interfaceC1359105Dm, 2550));
            MutableStateFlow style = interfaceC1359105Dm.getStyle();
            if (style != null) {
                BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new ContactPickerTitleBlock$onCreate$4$1(style, this, null), 3, null);
            }
        }
        List<InterfaceC390660FDh> list = this.s;
        if (list.isEmpty()) {
            ((View) this.x.getValue()).setVisibility(8);
        } else if (list.size() == 1) {
            String pageName = ((InterfaceC390660FDh) CollectionsKt___CollectionsKt.first((List) list)).getPageName();
            if (StringExtKt.isNotNullOrEmpty(pageName) && pageName != null) {
                ((View) this.x.getValue()).setVisibility(0);
                ((View) this.z.getValue()).setVisibility(8);
                ((TextView) this.y.getValue()).setText(pageName);
            } else {
                ((View) this.x.getValue()).setVisibility(8);
            }
        } else {
            ((TextView) this.y.getValue()).setText(((InterfaceC390660FDh) CollectionsKt___CollectionsKt.first((List) list)).getPageName());
            ((View) this.x.getValue()).setVisibility(0);
            ((View) this.z.getValue()).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) this.x.getValue(), new ACListenerS45S0100000_8(this, 23));
        }
        LJJIIJZLJL((InterfaceC390660FDh) CollectionsKt___CollectionsKt.first((List) this.s));
    }

    public final void LJJIIJZLJL(InterfaceC390660FDh interfaceC390660FDh) {
        if (Intrinsics.areEqual(interfaceC390660FDh, this.u.getValue())) {
            return;
        }
        ((TextView) this.y.getValue()).setText(interfaceC390660FDh.getPageName());
        BuildersKt__Builders_commonKt.launch$default(this, null, null, new ContactPickerTitleBlock$onSelectPage$1(this, interfaceC390660FDh, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chatprofile.block.core.Block
    public final View LJIIZILJ(Context context, ViewGroup.MarginLayoutParams layoutConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d174a, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ContactPickerTitleBlock(List<? extends InterfaceC390660FDh> pages, C390640FDf titleConfig) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        Intrinsics.checkNotNullParameter(titleConfig, "titleConfig");
        this.s = pages;
        this.f10572t = titleConfig;
        MutableStateFlow<InterfaceC390660FDh> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.u = MutableStateFlow;
        this.v = MutableStateFlow;
        this.w = LJIJJ(R.id.title);
        this.x = LJIJJ(R.id.zfj);
        this.y = LJIJJ(R.id.uwp);
        this.z = LJIJJ(R.id.xox);
        this.A = LJIJJ(R.id.r7z);
        this.B = LJIJJ(R.id.anp);
    }
}
