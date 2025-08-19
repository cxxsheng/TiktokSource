package com.ss.android.ugc.aweme.feed.widget;

import X.AbstractC916820ZrB;
import X.AbstractC924030a2o;
import X.C916520Zqh;
import X.C923430a1q;
import X.C923890a2a;
import X.C923940a2f;
import X.InterfaceC916870ZrG;
import X.InterfaceC923930a2e;
import android.content.Context;
import android.text.Layout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.livesdk.preview.merge.IPreviewClientComponentKey;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Part;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.AwemeUtilsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.livesdk.preview.base.BottomWidgetPriority;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.experiments.LiveFeedHWLayerOpt;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewFluencyOpt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.extendarea.adapter.ShoppingSlideChangeAdapter;
import com.ss.android.ugc.aweme.feed.widget.extendarea.presenter.AutoFetchExtendPresenter;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendAreaConfig;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendViewFlipper;
import com.ss.android.ugc.aweme.feed.widget.extendarea.view.GoldTaskPlatformExtendAreaView;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class ExtendAreaWidget extends AbstractC916820ZrB {
    public final IAdSupportService A;
    public final Lazy B;
    public final Lazy C;

    /* renamed from: t, reason: collision with root package name */
    public final ExtendAreaConfig f10140t;
    public Aweme u;
    public AutoFetchExtendPresenter v;
    public InterfaceC923930a2e w;
    public ExtendViewFlipper x;
    public final ArrayList<ExtendAreaConfig> y;
    public ExtendAreaConfig z;

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2290;
    }

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "ExtendAreaWidget";
    }

    @Override // X.AbstractC916820ZrB, X.AbstractC925730a5Y, com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.es0;
    }

    @Override // X.AbstractC916820ZrB
    public final InterfaceC916870ZrG ui() {
        return BottomWidgetPriority.EXTEND_AREA_WIDGET;
    }

    @Override // X.AbstractC925730a5Y, com.bytedance.android.livesdk.preview.merge.IPreviewDynamicWidget
    public final String getPreviewClientComponentKey() {
        IPreviewClientComponentKey.INSTANCE.getClass();
        return IPreviewClientComponentKey.LJFF;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        super.Yh();
        AutoFetchExtendPresenter autoFetchExtendPresenter = this.v;
        if (autoFetchExtendPresenter != null) {
            autoFetchExtendPresenter.LIZIZ();
        }
        InterfaceC923930a2e interfaceC923930a2e = this.w;
        if (interfaceC923930a2e != null) {
            interfaceC923930a2e.LIZJ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Zh() {
        super.Zh();
        AutoFetchExtendPresenter autoFetchExtendPresenter = this.v;
        if (autoFetchExtendPresenter != null) {
            autoFetchExtendPresenter.LIZ();
        }
        InterfaceC923930a2e interfaceC923930a2e = this.w;
        if (interfaceC923930a2e != null) {
            interfaceC923930a2e.LIZIZ();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void bi() {
        ViewGroup viewGroup;
        super.bi();
        if (LiveFeedHWLayerOpt.LIZJ() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(0, null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ci() {
        ViewGroup viewGroup;
        super.ci();
        if (LiveFeedHWLayerOpt.LIZJ() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(2, null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void gi() {
        ViewGroup viewGroup;
        super.gi();
        AutoFetchExtendPresenter autoFetchExtendPresenter = this.v;
        if (autoFetchExtendPresenter != null) {
            autoFetchExtendPresenter.LIZIZ();
        }
        InterfaceC923930a2e interfaceC923930a2e = this.w;
        if (interfaceC923930a2e != null) {
            interfaceC923930a2e.LIZ();
        }
        if (LiveFeedHWLayerOpt.LIZJ() && (viewGroup = this.containerView) != null) {
            viewGroup.setLayerType(2, null);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void hi() {
        super.hi();
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.setAlpha(1.0f);
        }
        ViewGroup viewGroup2 = this.containerView;
        if (viewGroup2 != null) {
            viewGroup2.setTranslationY(0.0f);
        }
        AutoFetchExtendPresenter autoFetchExtendPresenter = this.v;
        if (autoFetchExtendPresenter != null) {
            autoFetchExtendPresenter.LIZ();
        }
        InterfaceC923930a2e interfaceC923930a2e = this.w;
        if (interfaceC923930a2e != null) {
            interfaceC923930a2e.LJFF();
        }
    }

    @Override // X.AbstractC916820ZrB, com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        super.ti();
        AutoFetchExtendPresenter autoFetchExtendPresenter = this.v;
        if (autoFetchExtendPresenter != null) {
            autoFetchExtendPresenter.LIZ();
        }
        InterfaceC923930a2e interfaceC923930a2e = this.w;
        if (interfaceC923930a2e != null) {
            interfaceC923930a2e.unBind();
        }
        if (ABManager.getInstance().getBooleanValue(true, "live_preview_extend_bugfix", 31744, true)) {
            this.v = null;
            this.w = null;
        }
    }

    public ExtendAreaWidget() {
        ExtendAreaConfig.Builder builder = new ExtendAreaConfig.Builder();
        builder.LIZIZ(AFLambdaS380S0000000_22.get$arr$(174));
        builder.LJI = "nullConfig";
        ExtendAreaConfig extendAreaConfigLIZ = builder.LIZ();
        this.f10140t = extendAreaConfigLIZ;
        this.y = new ArrayList<>();
        this.z = extendAreaConfigLIZ;
        this.A = LiveAdSupportService.LJIJ();
        this.B = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(563));
        this.C = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(564));
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        ExtendViewFlipper extendViewFlipper;
        final int i;
        final int i2;
        final int i3;
        super.Wh();
        View view = this.contentView;
        if (view != null) {
            extendViewFlipper = (ExtendViewFlipper) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h4g);
        } else {
            extendViewFlipper = null;
        }
        this.x = extendViewFlipper;
        ArrayList<ExtendAreaConfig> arrayList = this.y;
        final Context context = this.context;
        if (context != null) {
            ExtendAreaConfig.Builder builder = new ExtendAreaConfig.Builder();
            builder.LIZIZ(AFLambdaS380S0000000_22.get$arr$(168));
            final ExtendViewFlipper extendViewFlipper2 = this.x;
            final VHPreviewContext vHPreviewContextEh = Eh();
            builder.LIZLLL = new InterfaceC923930a2e(extendViewFlipper2, vHPreviewContextEh) { // from class: X.0a2c
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public Aweme LIZJ;
                public Room LIZLLL;

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                    if (extendViewFlipper3 != null) {
                        extendViewFlipper3.LIZJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                    if (extendViewFlipper3 != null && (curExtendView = extendViewFlipper3.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                    if (extendViewFlipper3 != null && (curExtendView = extendViewFlipper3.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                    if (extendViewFlipper3 != null && (curExtendView = extendViewFlipper3.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                    if (extendViewFlipper3 != null && (curExtendView = extendViewFlipper3.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                    if (extendViewFlipper3 != null && (curExtendView = extendViewFlipper3.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJI(PreviewExtendArea previewExtendArea) {
                    PreviewExposeData previewExposeData;
                    Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
                    ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                    if (extendViewFlipper3 != null) {
                        extendViewFlipper3.LIZLLL(previewExtendArea, this.LIZJ);
                    }
                    Room room = this.LIZLLL;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(previewExtendArea);
                    }
                }

                {
                    this.LIZ = extendViewFlipper2;
                    this.LIZIZ = vHPreviewContextEh;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZJ = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LIZLLL = room;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            PreviewExposeData previewExposeData = room.exposeData;
                            String str = null;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            ExtendViewFlipper extendViewFlipper3 = this.LIZ;
                            if (extendViewFlipper3 != null) {
                                extendViewFlipper3.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            }
                        }
                    }
                }
            };
            builder.LJ = Ai(true);
            builder.LJFF = Ai(false);
            builder.LJI = "GoldTaskPlatfromConfig";
            builder.LJII = false;
            builder.LJIIIIZZ = false;
            AFLambdaS380S0000000_22 needBreak = AFLambdaS380S0000000_22.get$arr$(169);
            Intrinsics.checkNotNullParameter(needBreak, "needBreak");
            builder.LIZIZ = needBreak;
            final VHPreviewContext vHPreviewContextEh2 = Eh();
            builder.LIZJ = new AbstractC924030a2o(context, vHPreviewContextEh2) { // from class: X.0a2h
                public final /* synthetic */ int LIZ = 0;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new GoldTaskPlatformExtendAreaView(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0, context);
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh2;
                }
            };
            arrayList.add(builder.LIZ());
            ExtendAreaConfig.Builder builder2 = new ExtendAreaConfig.Builder();
            builder2.LIZIZ(AFLambdaS380S0000000_22.get$arr$(164));
            final ExtendViewFlipper extendViewFlipper3 = this.x;
            final VHPreviewContext vHPreviewContextEh3 = Eh();
            builder2.LIZLLL = new InterfaceC923930a2e(extendViewFlipper3, vHPreviewContextEh3) { // from class: X.0a2d
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public Aweme LIZJ;
                public Room LIZLLL;

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    ExtendViewFlipper extendViewFlipper4 = this.LIZ;
                    if (extendViewFlipper4 != null) {
                        extendViewFlipper4.LIZJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper4 = this.LIZ;
                    if (extendViewFlipper4 != null && (curExtendView = extendViewFlipper4.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper4 = this.LIZ;
                    if (extendViewFlipper4 != null && (curExtendView = extendViewFlipper4.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper4 = this.LIZ;
                    if (extendViewFlipper4 != null && (curExtendView = extendViewFlipper4.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper4 = this.LIZ;
                    if (extendViewFlipper4 != null && (curExtendView = extendViewFlipper4.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJI(PreviewExtendArea previewExtendArea) {
                    PreviewExposeData previewExposeData;
                    Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
                    ExtendViewFlipper extendViewFlipper4 = this.LIZ;
                    if (extendViewFlipper4 != null) {
                        extendViewFlipper4.LIZLLL(previewExtendArea, this.LIZJ);
                    }
                    Room room = this.LIZLLL;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(previewExtendArea);
                    }
                }

                {
                    this.LIZ = extendViewFlipper3;
                    this.LIZIZ = vHPreviewContextEh3;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZJ = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LIZLLL = room;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            PreviewExposeData previewExposeData = room.exposeData;
                            String str = null;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            ExtendViewFlipper extendViewFlipper4 = this.LIZ;
                            if (extendViewFlipper4 != null) {
                                extendViewFlipper4.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            }
                        }
                    }
                }
            };
            builder2.LJ = Ai(true);
            builder2.LJFF = Ai(false);
            builder2.LJI = "AdPlatformSmallIconConfig";
            builder2.LJII = true;
            builder2.LJIIIIZZ = false;
            final VHPreviewContext vHPreviewContextEh4 = Eh();
            builder2.LIZJ = new AbstractC924030a2o(context, vHPreviewContextEh4) { // from class: X.0a2i
                public final /* synthetic */ int LIZ = R.layout.__res_0x7f0d221b;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new C922560a0R(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d221b, context);
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh4;
                }
            };
            builder2.LJIIIZ = true;
            arrayList.add(builder2.LIZ());
            ExtendAreaConfig.Builder builder3 = new ExtendAreaConfig.Builder();
            builder3.LIZ = new ALambdaS906S0100000_22(this, 376);
            final ExtendViewFlipper extendViewFlipper4 = this.x;
            Intrinsics.checkNotNull(extendViewFlipper4);
            final VHPreviewContext vHPreviewContextEh5 = Eh();
            builder3.LIZLLL = new InterfaceC923930a2e(extendViewFlipper4, vHPreviewContextEh5) { // from class: X.0a2b
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public Aweme LIZJ;
                public Room LIZLLL;
                public ExtendAreaConfig LJ;

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView = this.LIZ.getCurExtendView();
                    if (curExtendView != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView = this.LIZ.getCurExtendView();
                    if (curExtendView != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                    AbstractC923030a1C curExtendView = this.LIZ.getCurExtendView();
                    if (curExtendView != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView = this.LIZ.getCurExtendView();
                    if (curExtendView != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView = this.LIZ.getCurExtendView();
                    if (curExtendView != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    this.LIZ.setMeasureAllChildren(true);
                    this.LIZ.LIZJ();
                }

                /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
                @Override // X.InterfaceC923930a2e
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LJI(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea r8) {
                    /*
                        Method dump skipped, instructions count: 379
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C923900a2b.LJI(com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea):void");
                }

                {
                    Intrinsics.checkNotNullParameter(extendViewFlipper4, "viewFlipper");
                    this.LIZ = extendViewFlipper4;
                    this.LIZIZ = vHPreviewContextEh5;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZJ = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LIZ.setMeasureAllChildren(false);
                        this.LIZLLL = room;
                        this.LJ = extendAreaConfig;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            PreviewExposeData previewExposeData = room.exposeData;
                            String str = null;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            this.LIZ.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            LayoutParamExtensionsKt.LJIIIZ(abstractC923030a1CLIZ, 80);
                        }
                    }
                }
            };
            builder3.LJI = "LiveLifeBigIconConfig";
            builder3.LJII = false;
            builder3.LJIIIIZZ = false;
            final VHPreviewContext vHPreviewContextEh6 = Eh();
            builder3.LIZJ = new AbstractC924030a2o(context, vHPreviewContextEh6) { // from class: X.0a2j
                public final /* synthetic */ int LIZ = R.layout.__res_0x7f0d222f;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new C922910a10(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(R.layout.__res_0x7f0d222f, context);
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh6;
                }
            };
            arrayList.add(builder3.LIZ());
            ExtendAreaConfig.Builder builder4 = new ExtendAreaConfig.Builder();
            builder4.LIZIZ(AFLambdaS380S0000000_22.get$arr$(167));
            builder4.LIZLLL = new C923890a2a(this.x, Eh(), context);
            builder4.LJ = Ai(true);
            builder4.LJFF = Ai(false);
            builder4.LJI = "GamePromoteSmallIconConfig";
            builder4.LJII = true;
            builder4.LJIIIIZZ = false;
            final VHPreviewContext vHPreviewContextEh7 = Eh();
            final int i4 = R.layout.__res_0x7f0d2230;
            builder4.LIZJ = new AbstractC924030a2o(i4, context, vHPreviewContextEh7) { // from class: X.0a2l
                public final /* synthetic */ int LIZ;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new C922570a0S(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(i4, context);
                    this.LIZ = i4;
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh7;
                }
            };
            arrayList.add(builder4.LIZ());
            ExtendAreaConfig.Builder builder5 = new ExtendAreaConfig.Builder();
            builder5.LIZIZ(AFLambdaS380S0000000_22.get$arr$(173));
            final ExtendViewFlipper extendViewFlipper5 = this.x;
            final VHPreviewContext vHPreviewContextEh8 = Eh();
            builder5.LIZLLL = new InterfaceC923930a2e(extendViewFlipper5, vHPreviewContextEh8, this) { // from class: X.0a2Z
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public final VHWidget LIZJ;
                public Aweme LIZLLL;
                public Room LJ;

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    ExtendViewFlipper extendViewFlipper6 = this.LIZ;
                    if (extendViewFlipper6 != null) {
                        extendViewFlipper6.LIZJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper6 = this.LIZ;
                    if (extendViewFlipper6 != null && (curExtendView = extendViewFlipper6.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper6 = this.LIZ;
                    if (extendViewFlipper6 != null && (curExtendView = extendViewFlipper6.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper6 = this.LIZ;
                    if (extendViewFlipper6 != null && (curExtendView = extendViewFlipper6.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper6 = this.LIZ;
                    if (extendViewFlipper6 != null && (curExtendView = extendViewFlipper6.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper6 = this.LIZ;
                    if (extendViewFlipper6 != null && (curExtendView = extendViewFlipper6.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                    PreviewExposeData previewExposeData;
                    Room room = this.LJ;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(null);
                    }
                    VHWidget.si(this.LIZJ, C923440a1r.class, null, 6);
                }

                @Override // X.InterfaceC923930a2e
                public final void LJI(PreviewExtendArea previewExtendArea) {
                    PreviewExposeData previewExposeData;
                    C923430a1q c923430a1q;
                    ExtendViewFlipper extendViewFlipper6;
                    Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
                    ExtendViewFlipper extendViewFlipper7 = this.LIZ;
                    AbstractC923030a1C curExtendView = null;
                    if (extendViewFlipper7 != null) {
                        curExtendView = extendViewFlipper7.getCurExtendView();
                    }
                    if ((curExtendView instanceof C923430a1q) && (c923430a1q = (C923430a1q) curExtendView) != null && !c923430a1q.k && (extendViewFlipper6 = this.LIZ) != null) {
                        extendViewFlipper6.LIZLLL(previewExtendArea, this.LIZLLL);
                    }
                    Room room = this.LJ;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(previewExtendArea);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "wiget");
                    this.LIZ = extendViewFlipper5;
                    this.LIZIZ = vHPreviewContextEh8;
                    this.LIZJ = this;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZLLL = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LJ = room;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            if (abstractC923030a1CLIZ instanceof C923430a1q) {
                                ((C923430a1q) abstractC923030a1CLIZ).setUnRecyclableData(c922050Zzc);
                            }
                            String str = null;
                            VHWidget.Mh(this.LIZJ, C923440a1r.class, null, 6);
                            PreviewExposeData previewExposeData = room.exposeData;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            ExtendViewFlipper extendViewFlipper6 = this.LIZ;
                            if (extendViewFlipper6 != null) {
                                extendViewFlipper6.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            }
                        }
                    }
                }
            };
            builder5.LJ = Ai(true);
            builder5.LJFF = Ai(false);
            builder5.LJI = "WithTitleSmallIconConfig";
            builder5.LJII = false;
            builder5.LJIIIIZZ = true;
            int i5 = C923430a1q.y;
            final VHPreviewContext vHPreviewContextEh9 = Eh();
            final int i6 = R.layout.__res_0x7f0d2222;
            builder5.LIZJ = new AbstractC924030a2o(i6, context, vHPreviewContextEh9) { // from class: X.0a2g
                public final /* synthetic */ int LIZ;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new C923430a1q(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(i6, context);
                    this.LIZ = i6;
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh9;
                }
            };
            arrayList.add(builder5.LIZ());
            ExtendAreaConfig.Builder builder6 = new ExtendAreaConfig.Builder();
            builder6.LIZIZ(AFLambdaS380S0000000_22.get$arr$(166));
            final ExtendViewFlipper extendViewFlipper6 = this.x;
            final VHPreviewContext vHPreviewContextEh10 = Eh();
            builder6.LIZLLL = new InterfaceC923930a2e(extendViewFlipper6, vHPreviewContextEh10, this) { // from class: X.0a2Z
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public final VHWidget LIZJ;
                public Aweme LIZLLL;
                public Room LJ;

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    ExtendViewFlipper extendViewFlipper62 = this.LIZ;
                    if (extendViewFlipper62 != null) {
                        extendViewFlipper62.LIZJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper62 = this.LIZ;
                    if (extendViewFlipper62 != null && (curExtendView = extendViewFlipper62.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper62 = this.LIZ;
                    if (extendViewFlipper62 != null && (curExtendView = extendViewFlipper62.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper62 = this.LIZ;
                    if (extendViewFlipper62 != null && (curExtendView = extendViewFlipper62.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper62 = this.LIZ;
                    if (extendViewFlipper62 != null && (curExtendView = extendViewFlipper62.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper62 = this.LIZ;
                    if (extendViewFlipper62 != null && (curExtendView = extendViewFlipper62.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                    PreviewExposeData previewExposeData;
                    Room room = this.LJ;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(null);
                    }
                    VHWidget.si(this.LIZJ, C923440a1r.class, null, 6);
                }

                @Override // X.InterfaceC923930a2e
                public final void LJI(PreviewExtendArea previewExtendArea) {
                    PreviewExposeData previewExposeData;
                    C923430a1q c923430a1q;
                    ExtendViewFlipper extendViewFlipper62;
                    Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
                    ExtendViewFlipper extendViewFlipper7 = this.LIZ;
                    AbstractC923030a1C curExtendView = null;
                    if (extendViewFlipper7 != null) {
                        curExtendView = extendViewFlipper7.getCurExtendView();
                    }
                    if ((curExtendView instanceof C923430a1q) && (c923430a1q = (C923430a1q) curExtendView) != null && !c923430a1q.k && (extendViewFlipper62 = this.LIZ) != null) {
                        extendViewFlipper62.LIZLLL(previewExtendArea, this.LIZLLL);
                    }
                    Room room = this.LJ;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(previewExtendArea);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "wiget");
                    this.LIZ = extendViewFlipper6;
                    this.LIZIZ = vHPreviewContextEh10;
                    this.LIZJ = this;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZLLL = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LJ = room;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            if (abstractC923030a1CLIZ instanceof C923430a1q) {
                                ((C923430a1q) abstractC923030a1CLIZ).setUnRecyclableData(c922050Zzc);
                            }
                            String str = null;
                            VHWidget.Mh(this.LIZJ, C923440a1r.class, null, 6);
                            PreviewExposeData previewExposeData = room.exposeData;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            ExtendViewFlipper extendViewFlipper62 = this.LIZ;
                            if (extendViewFlipper62 != null) {
                                extendViewFlipper62.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            }
                        }
                    }
                }
            };
            builder6.LJ = Ai(true);
            builder6.LJFF = Ai(false);
            builder6.LJI = "WithTitleBigIconConfig";
            builder6.LJII = false;
            builder6.LJIIIIZZ = true;
            final VHPreviewContext vHPreviewContextEh11 = Eh();
            final int i7 = R.layout.__res_0x7f0d2221;
            builder6.LIZJ = new AbstractC924030a2o(i7, context, vHPreviewContextEh11) { // from class: X.0a2g
                public final /* synthetic */ int LIZ;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new C923430a1q(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(i7, context);
                    this.LIZ = i7;
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh11;
                }
            };
            arrayList.add(builder6.LIZ());
            if (ABManager.getInstance().getBooleanValue(true, "live_extend_area_enable_show_vip", 31744, true)) {
                ExtendAreaConfig.Builder builder7 = new ExtendAreaConfig.Builder();
                builder7.LIZIZ(AFLambdaS380S0000000_22.get$arr$(171));
                builder7.LIZLLL = new ShoppingSlideChangeAdapter(this.x, Eh());
                builder7.LJ = Ai(true);
                builder7.LJFF = Ai(false);
                builder7.LJI = "ShoppingIconPlatformConfig";
                builder7.LJII = true;
                builder7.LJIIIIZZ = false;
                if (C916520Zqh.LIZ) {
                    i3 = R.layout.__res_0x7f0d2231;
                } else {
                    i3 = R.layout.__res_0x7f0d2230;
                }
                final VHPreviewContext vHPreviewContextEh12 = Eh();
                builder7.LIZJ = new AbstractC924030a2o(i3, context, vHPreviewContextEh12) { // from class: X.0a2m
                    public final /* synthetic */ int LIZ;
                    public final /* synthetic */ Context LIZIZ;
                    public final /* synthetic */ VHPreviewContext LIZJ;

                    @Override // X.AbstractC924020a2n
                    public final AbstractC923030a1C LIZ() {
                        return new C922570a0S(this.LIZ, this.LIZIZ, this.LIZJ) { // from class: X.0a0T
                            public static final /* synthetic */ int s = 0;

                            @Override // X.C922570a0S, X.AbstractC923030a1C
                            public final boolean LIZIZ(PreviewExtendArea previewExtendArea) {
                                String extraBusiness;
                                if (super.LIZIZ(previewExtendArea)) {
                                    PreviewExtendArea data = getData();
                                    String extraBusiness2 = null;
                                    if (data != null) {
                                        extraBusiness = data.getExtraBusiness();
                                    } else {
                                        extraBusiness = null;
                                    }
                                    if (previewExtendArea != null) {
                                        extraBusiness2 = previewExtendArea.getExtraBusiness();
                                    }
                                    if (Intrinsics.areEqual(extraBusiness, extraBusiness2)) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }

                            @Override // X.C922570a0S, X.AbstractC922540a0P, X.AbstractC923030a1C, android.view.View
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
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.ShoppingExtendAreaView", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_ShoppingExtendAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            {
                                Intrinsics.checkNotNullParameter(context, "context");
                            }
                        };
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(i3, context);
                        this.LIZ = i3;
                        this.LIZIZ = context;
                        this.LIZJ = vHPreviewContextEh12;
                    }
                };
                arrayList.add(builder7.LIZ());
            }
            ExtendAreaConfig.Builder builder8 = new ExtendAreaConfig.Builder();
            builder8.LIZIZ(AFLambdaS380S0000000_22.get$arr$(172));
            final ExtendViewFlipper extendViewFlipper7 = this.x;
            final VHPreviewContext vHPreviewContextEh13 = Eh();
            builder8.LIZLLL = new InterfaceC923930a2e(extendViewFlipper7, vHPreviewContextEh13) { // from class: X.0a2c
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public Aweme LIZJ;
                public Room LIZLLL;

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null) {
                        extendViewFlipper32.LIZJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJI(PreviewExtendArea previewExtendArea) {
                    PreviewExposeData previewExposeData;
                    Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null) {
                        extendViewFlipper32.LIZLLL(previewExtendArea, this.LIZJ);
                    }
                    Room room = this.LIZLLL;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(previewExtendArea);
                    }
                }

                {
                    this.LIZ = extendViewFlipper7;
                    this.LIZIZ = vHPreviewContextEh13;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZJ = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LIZLLL = room;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            PreviewExposeData previewExposeData = room.exposeData;
                            String str = null;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                            if (extendViewFlipper32 != null) {
                                extendViewFlipper32.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            }
                        }
                    }
                }
            };
            builder8.LJ = Ai(true);
            builder8.LJFF = Ai(false);
            builder8.LJI = "PlatformSmallIconConfig";
            builder8.LJII = true;
            builder8.LJIIIIZZ = false;
            boolean z = C916520Zqh.LIZ;
            if (z) {
                i4 = R.layout.__res_0x7f0d2231;
            }
            final VHPreviewContext vHPreviewContextEh14 = Eh();
            builder8.LIZJ = new AbstractC924030a2o(i4, context, vHPreviewContextEh14) { // from class: X.0a2l
                public final /* synthetic */ int LIZ;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new C922570a0S(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(i4, context);
                    this.LIZ = i4;
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh14;
                }
            };
            arrayList.add(builder8.LIZ());
            ExtendAreaConfig.Builder builder9 = new ExtendAreaConfig.Builder();
            builder9.LIZIZ(AFLambdaS380S0000000_22.get$arr$(165));
            final ExtendViewFlipper extendViewFlipper8 = this.x;
            final VHPreviewContext vHPreviewContextEh15 = Eh();
            builder9.LIZLLL = new InterfaceC923930a2e(extendViewFlipper8, vHPreviewContextEh15) { // from class: X.0a2c
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public Aweme LIZJ;
                public Room LIZLLL;

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null) {
                        extendViewFlipper32.LIZJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJI(PreviewExtendArea previewExtendArea) {
                    PreviewExposeData previewExposeData;
                    Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null) {
                        extendViewFlipper32.LIZLLL(previewExtendArea, this.LIZJ);
                    }
                    Room room = this.LIZLLL;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(previewExtendArea);
                    }
                }

                {
                    this.LIZ = extendViewFlipper8;
                    this.LIZIZ = vHPreviewContextEh15;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZJ = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LIZLLL = room;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            PreviewExposeData previewExposeData = room.exposeData;
                            String str = null;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                            if (extendViewFlipper32 != null) {
                                extendViewFlipper32.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            }
                        }
                    }
                }
            };
            builder9.LJ = Ai(true);
            builder9.LJFF = Ai(false);
            builder9.LJI = "PlatformBigIconConfig";
            builder9.LJII = true;
            builder9.LJIIIIZZ = false;
            if (z) {
                i = R.layout.__res_0x7f0d222c;
            } else {
                i = R.layout.__res_0x7f0d222b;
            }
            final VHPreviewContext vHPreviewContextEh16 = Eh();
            builder9.LIZJ = new AbstractC924030a2o(i, context, vHPreviewContextEh16) { // from class: X.0a2l
                public final /* synthetic */ int LIZ;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new C922570a0S(this.LIZ, this.LIZIZ, this.LIZJ);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(i, context);
                    this.LIZ = i;
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh16;
                }
            };
            arrayList.add(builder9.LIZ());
            ExtendAreaConfig.Builder builder10 = new ExtendAreaConfig.Builder();
            builder10.LIZIZ(AFLambdaS380S0000000_22.get$arr$(170));
            builder10.LJI = "OldConfig";
            final ExtendViewFlipper extendViewFlipper9 = this.x;
            final VHPreviewContext vHPreviewContextEh17 = Eh();
            builder10.LIZLLL = new InterfaceC923930a2e(extendViewFlipper9, vHPreviewContextEh17) { // from class: X.0a2c
                public final ExtendViewFlipper LIZ;
                public final VHPreviewContext LIZIZ;
                public Aweme LIZJ;
                public Room LIZLLL;

                @Override // X.InterfaceC923930a2e
                public final void LIZLLL() {
                }

                @Override // X.InterfaceC923930a2e
                public final void onResume() {
                }

                @Override // X.InterfaceC923930a2e
                public final void unBind() {
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null) {
                        extendViewFlipper32.LIZJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZIZ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LIZJ() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJFF();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJFF() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void onPause() {
                    AbstractC923030a1C curExtendView;
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null && (curExtendView = extendViewFlipper32.getCurExtendView()) != null) {
                        curExtendView.LJ();
                    }
                }

                @Override // X.InterfaceC923930a2e
                public final void LJI(PreviewExtendArea previewExtendArea) {
                    PreviewExposeData previewExposeData;
                    Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
                    ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                    if (extendViewFlipper32 != null) {
                        extendViewFlipper32.LIZLLL(previewExtendArea, this.LIZJ);
                    }
                    Room room = this.LIZLLL;
                    if (room != null && (previewExposeData = room.exposeData) != null) {
                        previewExposeData.setPreviewExtend(previewExtendArea);
                    }
                }

                {
                    this.LIZ = extendViewFlipper9;
                    this.LIZIZ = vHPreviewContextEh17;
                }

                @Override // X.InterfaceC923930a2e
                public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
                    Room room;
                    AbstractC923030a1C abstractC923030a1CLIZ;
                    PreviewExtendArea previewExtend;
                    Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
                    if (aweme == null) {
                        return;
                    }
                    this.LIZJ = aweme;
                    IRoom liveRoom = aweme.getLiveRoom();
                    if (liveRoom != null && (room = AwemeUtilsKt.toRoom(liveRoom)) != null) {
                        this.LIZLLL = room;
                        AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
                        if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                            PreviewExposeData previewExposeData = room.exposeData;
                            String str = null;
                            if (previewExposeData != null) {
                                previewExtend = previewExposeData.getPreviewExtend();
                            } else {
                                previewExtend = null;
                            }
                            VHPreviewContext vHPreviewContext = this.LIZIZ;
                            if (vHPreviewContext != null) {
                                str = vHPreviewContext.j;
                            }
                            abstractC923030a1CLIZ.LIZ(previewExtend, aweme, str);
                            ExtendViewFlipper extendViewFlipper32 = this.LIZ;
                            if (extendViewFlipper32 != null) {
                                extendViewFlipper32.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                            }
                        }
                    }
                }
            };
            builder10.LJII = true;
            builder10.LJIIIIZZ = false;
            builder10.LJ = Ai(true);
            builder10.LJFF = Ai(false);
            if (z) {
                i2 = R.layout.__res_0x7f0d221d;
            } else {
                i2 = R.layout.__res_0x7f0d221c;
            }
            final VHPreviewContext vHPreviewContextEh18 = Eh();
            builder10.LIZJ = new AbstractC924030a2o(i2, context, vHPreviewContextEh18) { // from class: X.0a2k
                public final /* synthetic */ int LIZ;
                public final /* synthetic */ Context LIZIZ;
                public final /* synthetic */ VHPreviewContext LIZJ;

                @Override // X.AbstractC924020a2n
                public final AbstractC923030a1C LIZ() {
                    return new AbstractC922540a0P(this.LIZ, this.LIZIZ, this.LIZJ) { // from class: X.0a0W
                        public static final /* synthetic */ int p = 0;
                        public final DmtTextView j;
                        public final DmtTextView k;
                        public final DmtTextView l;

                        /* renamed from: m, reason: collision with root package name */
                        public final DmtTextView f2700m;
                        public final View n;
                        public final DmtTextView o;

                        @Override // X.AbstractC923030a1C
                        public String getTagString() {
                            return "OldExtendAreaView";
                        }

                        @Override // X.AbstractC923030a1C
                        public PreviewExtendArea getData() {
                            return getMExtendData();
                        }

                        @Override // X.AbstractC922540a0P, X.AbstractC923030a1C
                        public final void LJFF() {
                            super.LJFF();
                            DmtTextView dmtTextView = this.l;
                            if (dmtTextView != null) {
                                try {
                                    Layout layout = dmtTextView.getLayout();
                                    boolean z2 = true;
                                    if (layout == null || layout.getEllipsisCount(dmtTextView.getLineCount() - 1) <= 0) {
                                        z2 = false;
                                    }
                                    setExtendAreaTextOmitData(z2);
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.old4", "ovs", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                        }

                        @Override // X.AbstractC923030a1C
                        public final void LJIIIIZZ() {
                            DmtTextView dmtTextView = this.j;
                            if (dmtTextView != null) {
                                dmtTextView.setText((CharSequence) null);
                            }
                            DmtTextView dmtTextView2 = this.k;
                            if (dmtTextView2 != null) {
                                dmtTextView2.setText((CharSequence) null);
                            }
                            DmtTextView dmtTextView3 = this.l;
                            if (dmtTextView3 != null) {
                                dmtTextView3.setText((CharSequence) null);
                            }
                            DmtTextView dmtTextView4 = this.f2700m;
                            if (dmtTextView4 != null) {
                                dmtTextView4.setText((CharSequence) null);
                            }
                            View view2 = this.n;
                            if (view2 != null) {
                                C915890Zpg.LIZLLL(view2);
                            }
                            DmtTextView dmtTextView5 = this.o;
                            if (dmtTextView5 != null) {
                                dmtTextView5.setText((CharSequence) null);
                            }
                        }

                        @Override // X.AbstractC922540a0P, X.AbstractC923030a1C, android.view.View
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
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.old4", "com_ss_android_ugc_aweme_feed_widget_extendarea_view_OldExtendAreaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        @Override // X.AbstractC923030a1C
                        public final boolean LIZIZ(PreviewExtendArea previewExtendArea) {
                            List<Part> rightPart;
                            List<Part> midPart;
                            List<Part> rightPart2;
                            List<Part> midPart2;
                            String extendPreText;
                            String extendPreText2;
                            String extendText;
                            PreviewExtendArea data = getData();
                            String extendText2 = null;
                            if (data != null) {
                                rightPart = data.getRightPart();
                            } else {
                                rightPart = null;
                            }
                            String strLIZLLL = AbstractC923030a1C.LIZLLL(rightPart);
                            if (data != null) {
                                midPart = data.getMidPart();
                            } else {
                                midPart = null;
                            }
                            String strLIZLLL2 = AbstractC923030a1C.LIZLLL(midPart);
                            if (previewExtendArea != null) {
                                rightPart2 = previewExtendArea.getRightPart();
                            } else {
                                rightPart2 = null;
                            }
                            String strLIZLLL3 = AbstractC923030a1C.LIZLLL(rightPart2);
                            if (previewExtendArea != null) {
                                midPart2 = previewExtendArea.getMidPart();
                            } else {
                                midPart2 = null;
                            }
                            String strLIZLLL4 = AbstractC923030a1C.LIZLLL(midPart2);
                            if (TextUtils.equals(strLIZLLL, strLIZLLL3) && TextUtils.equals(strLIZLLL2, strLIZLLL4)) {
                                if (data != null) {
                                    extendPreText = data.getExtendPreText();
                                } else {
                                    extendPreText = null;
                                }
                                if (previewExtendArea != null) {
                                    extendPreText2 = previewExtendArea.getExtendPreText();
                                } else {
                                    extendPreText2 = null;
                                }
                                if (TextUtils.equals(extendPreText, extendPreText2)) {
                                    if (data != null) {
                                        extendText = data.getExtendText();
                                    } else {
                                        extendText = null;
                                    }
                                    if (previewExtendArea != null) {
                                        extendText2 = previewExtendArea.getExtendText();
                                    }
                                    if (TextUtils.equals(extendText, extendText2)) {
                                        return true;
                                    }
                                    return false;
                                }
                                return false;
                            }
                            return false;
                        }

                        private final void setExtendAreaTextOmitData(boolean z2) throws JSONException {
                            Room roomLIZ;
                            PreviewExposeData previewExposeData;
                            PreviewExtendArea previewExtend;
                            String extra;
                            boolean z3;
                            Room roomLIZ2;
                            PreviewExposeData previewExposeData2;
                            PreviewExtendArea previewExtend2;
                            Aweme mAweme = getMAweme();
                            if (mAweme != null && (roomLIZ = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(mAweme)) != null && (previewExposeData = roomLIZ.exposeData) != null && (previewExtend = previewExposeData.getPreviewExtend()) != null && (extra = previewExtend.getExtra()) != null) {
                                int i8 = 1;
                                if (extra.length() > 0) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z3 && StringsKt__StringsKt.contains$default((CharSequence) extra, (CharSequence) "life_expand_title_info", false, 2, (Object) null)) {
                                    try {
                                        JSONObject jSONObject = new JSONObject(extra);
                                        String strOptString = jSONObject.optString("life_expand_title_info");
                                        if (strOptString != null && strOptString.length() != 0) {
                                            JSONObject jSONObject2 = new JSONObject(strOptString);
                                            if (z2) {
                                                i8 = 0;
                                            }
                                            jSONObject2.put("is_full_content", i8);
                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                            jSONObject.put("life_expand_title_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                            Aweme mAweme2 = getMAweme();
                                            if (mAweme2 != null && (roomLIZ2 = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(mAweme2)) != null && (previewExposeData2 = roomLIZ2.exposeData) != null && (previewExtend2 = previewExposeData2.getPreviewExtend()) != null) {
                                                previewExtend2.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                            }
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.ext8.v.old4", "seext3areteomd", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                }
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            SmartImageView smartImageView;
                            DmtTextView dmtTextView;
                            DmtTextView dmtTextView2;
                            DmtTextView dmtTextView3;
                            DmtTextView dmtTextView4;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            super(i, context, vHPreviewContext);
                            Intrinsics.checkNotNullParameter(context, "context");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, this, true);
                            setMExtendContainer(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o5o);
                            } else {
                                smartImageView = null;
                            }
                            setMPreIcon(smartImageView);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o5p);
                            } else {
                                dmtTextView = null;
                            }
                            this.j = dmtTextView;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_n_res_0x7f0a721a);
                            } else {
                                dmtTextView2 = null;
                            }
                            this.k = dmtTextView2;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                dmtTextView3 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_m_res_0x7f0a7219);
                            } else {
                                dmtTextView3 = null;
                            }
                            this.l = dmtTextView3;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                dmtTextView4 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.q_q_res_0x7f0a721d);
                            } else {
                                dmtTextView4 = null;
                            }
                            this.f2700m = dmtTextView4;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o5r);
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                            }
                            this.n = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            this.o = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null ? (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v__) : null;
                        }

                        @Override // X.AbstractC923030a1C
                        public final void LIZ(PreviewExtendArea previewExtendArea, Aweme aweme, String str) {
                            List<String> list;
                            int i8;
                            super.LIZ(previewExtendArea, aweme, str);
                            if (previewExtendArea == null) {
                                return;
                            }
                            if (previewExtendArea.getExtendIcon() == null) {
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f0827ab);
                                lightenImageRequestBuilderLoad.into(getMPreIcon());
                                lightenImageRequestBuilderLoad.display();
                            } else {
                                ImageModel extendIcon = previewExtendArea.getExtendIcon();
                                if (extendIcon != null) {
                                    list = extendIcon.mUrls;
                                } else {
                                    list = null;
                                }
                                LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(new BaseImageUrlModel(list));
                                lightenImageRequestBuilderLoad2.into(getMPreIcon());
                                lightenImageRequestBuilderLoad2.display();
                            }
                            DmtTextView dmtTextView = this.j;
                            if (dmtTextView != null) {
                                dmtTextView.setText(previewExtendArea.getExtendPreText());
                            }
                            List<Part> midPart = previewExtendArea.getMidPart();
                            if (midPart != null && !midPart.isEmpty()) {
                                LJI(this.k, this.l, this.f2700m, midPart, false, 0);
                                View view2 = this.n;
                                if (view2 != null) {
                                    if (previewExtendArea.getNeedDelimiter()) {
                                        i8 = 0;
                                    } else {
                                        i8 = 8;
                                    }
                                    view2.setVisibility(i8);
                                }
                                DmtTextView dmtTextView2 = this.o;
                                if (dmtTextView2 != null) {
                                    List<Part> rightPart = previewExtendArea.getRightPart();
                                    if (rightPart == null) {
                                        rightPart = CollectionsKt__CollectionsKt.emptyList();
                                    }
                                    dmtTextView2.setText(LIZJ(rightPart, this.o, false, 0));
                                    return;
                                }
                                return;
                            }
                            C915890Zpg.LIZLLL(this);
                        }
                    };
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(i2, context);
                    this.LIZ = i2;
                    this.LIZIZ = context;
                    this.LIZJ = vHPreviewContextEh18;
                }
            };
            arrayList.add(builder10.LIZ());
        }
        arrayList.add(this.f10140t);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Sh(int i) {
        super.Sh(i);
        AutoFetchExtendPresenter autoFetchExtendPresenter = this.v;
        if (autoFetchExtendPresenter != null) {
            autoFetchExtendPresenter.LIZ();
        }
        InterfaceC923930a2e interfaceC923930a2e = this.w;
        if (interfaceC923930a2e != null) {
            interfaceC923930a2e.onPause();
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Uh(int i) {
        super.Uh(i);
        AutoFetchExtendPresenter autoFetchExtendPresenter = this.v;
        if (autoFetchExtendPresenter != null) {
            autoFetchExtendPresenter.LIZIZ();
        }
        InterfaceC923930a2e interfaceC923930a2e = this.w;
        if (interfaceC923930a2e != null) {
            interfaceC923930a2e.onResume();
        }
    }

    public final Animation Ai(boolean z) {
        if (!ABManager.getInstance().getBooleanValue(true, "live_preview_extend_area_anim_exp", 31744, false) && !C923940a2f.LIZIZ) {
            if (LivePreviewFluencyOpt.LIZ()) {
                if (z) {
                    return (Animation) this.B.getValue();
                }
                return (Animation) this.C.getValue();
            }
            if (z) {
                return AnimationUtils.loadAnimation(this.context, R.anim.__res_0x7f0101e1);
            }
            return AnimationUtils.loadAnimation(this.context, R.anim.__res_0x7f0101e2);
        }
        return null;
    }

    public final void Ci(int i) {
        Room roomLIZ;
        String ownerUserIdString;
        Long lValueOf;
        String str;
        Object requestId;
        PreviewExposeData previewExposeData;
        PreviewExtendArea previewExtend;
        Aweme aweme = this.u;
        Integer numValueOf = null;
        if (aweme != null) {
            roomLIZ = com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt.LIZ(aweme);
        } else {
            roomLIZ = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (roomLIZ != null) {
            ownerUserIdString = roomLIZ.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", ownerUserIdString);
        if (roomLIZ != null) {
            lValueOf = Long.valueOf(roomLIZ.getId());
        } else {
            lValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("room_id", lValueOf);
        VHPreviewContext vHPreviewContextEh = Eh();
        if (vHPreviewContextEh != null) {
            str = vHPreviewContextEh.j;
        } else {
            str = null;
        }
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
        eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("refresh_type", i);
        if (roomLIZ != null && (previewExposeData = roomLIZ.exposeData) != null && (previewExtend = previewExposeData.getPreviewExtend()) != null) {
            numValueOf = Integer.valueOf(previewExtend.getExtendType());
        }
        eventMapBuilderNewBuilder.appendParam("expand_area_type", numValueOf);
        Aweme aweme2 = this.u;
        if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
            requestId = 0;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_expand_area_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.ExtendAreaWidget", "com.ss.android.ugc.aweme.feed.widget.ExtendAreaWidget", "logExpandAreaRefresh", "(I)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Qh(com.bytedance.android.livesdkapi.depend.model.live.Room r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.ExtendAreaWidget.Qh(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0070 A[PHI: r6
      0x0070: PHI (r6v1 com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea) = 
      (r6v0 com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea)
      (r6v3 com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea)
      (r6v3 com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea)
     binds: [B:23:0x0033, B:28:0x003f, B:30:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AbstractC916820ZrB, X.InterfaceC925810a5g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r2(com.bytedance.android.livesdkapi.depend.model.live.Room r8, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof X.C920120ZwV
            r6 = 0
            if (r0 == 0) goto L31
            X.0ZwV r9 = (X.C920120ZwV) r9
        L7:
            r5 = 0
            if (r9 == 0) goto L81
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r9.x2
            if (r4 == 0) goto L81
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r4)
            if (r0 == 0) goto L2b
            com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea r2 = r0.getAdPreviewExtendAreaInfo()
            if (r2 == 0) goto L2b
            int r1 = r2.getExtendType()
            r0 = 15
            if (r1 != r0) goto L2b
            if (r8 == 0) goto L2b
            com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData r0 = r8.exposeData
            if (r0 == 0) goto L2b
            r0.setPreviewExtend(r2)
        L2b:
            boolean r0 = X.C215700lc.LIZ
            r3 = 1
            if (r0 != 0) goto L33
            return r3
        L31:
            r9 = r6
            goto L7
        L33:
            if (r8 == 0) goto L70
            com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData r0 = r8.exposeData
            if (r0 == 0) goto L3d
            com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea r6 = r0.getPreviewExtend()
        L3d:
            com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData r0 = r8.exposeData
            if (r0 == 0) goto L70
            com.bytedance.android.livesdkapi.depend.model.live.PreviewSwitch r0 = r0.getPreviewSwitch()
            if (r0 == 0) goto L70
            int r0 = r0.extendArea
        L49:
            r2 = 4
            java.lang.String r1 = "ExtendAreaWidget_"
            if (r0 <= 0) goto L7c
            if (r6 == 0) goto L7c
            java.util.List r0 = r6.getMidPart()
            if (r0 == 0) goto L7c
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r3) goto L7c
            boolean r0 = r4.isAd()
            if (r0 == 0) goto L72
            boolean r0 = X.C01KA.LIZ(r4)
            if (r0 != 0) goto L72
            java.lang.String r0 = "Load: ad blocks the display of preview extend area"
            X.C1EWD.LIZJ(r2, r1, r0)
            return r5
        L70:
            r0 = 1
            goto L49
        L72:
            com.ss.android.ugc.aweme.growth_shopping_api.IGrowthShoppingService r0 = com.ss.android.ugc.aweme.downgradeimpl.GrowthShoppingDowngradeImpl.LJIL()
            if (r0 == 0) goto L7b
            r0.LIZ()
        L7b:
            return r3
        L7c:
            java.lang.String r0 = "extendData?.midPart?.isNotEmpty() == false"
            X.C1EWD.LIZJ(r2, r1, r0)
        L81:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.ExtendAreaWidget.r2(com.bytedance.android.livesdkapi.depend.model.live.Room, com.bytedance.livesdk.preview.viewmodel.VHPreviewContext):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void zi(com.ss.android.ugc.aweme.feed.model.Aweme r11, com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea r12, boolean r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.ExtendAreaWidget.zi(com.ss.android.ugc.aweme.feed.model.Aweme, com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea, boolean):void");
    }
}
