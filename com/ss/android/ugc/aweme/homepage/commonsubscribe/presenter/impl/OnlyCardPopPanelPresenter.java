package com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl;

import X.C0ERO;
import X.C0FUG;
import X.C0FUK;
import X.C0FUP;
import X.C0FUQ;
import X.C0FUV;
import X.C390130FBg;
import X.C390150FBi;
import X.C394760FTb;
import X.C395020FUb;
import X.InterfaceC390170FBk;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierNode;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeChannel;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribeStatus;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeOptimizeConfig;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.api.CommonSubscribeApi;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl.OnlyCardPopPanelPresenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public final class OnlyCardPopPanelPresenter extends C0FUP {
    public boolean LIZJ;
    public DuxButton LIZLLL;

    @Override // X.C0FUP
    public final int LIZ() {
        if (this.LIZIZ.LJI) {
            return R.layout.__res_0x7f0d154b;
        }
        return R.layout.__res_0x7f0d154e;
    }

    public final void LIZLLL() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.LIZIZ.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ.LIZ(), this.LIZ.LIZ().getString(R.string.__res_0x7f111d78), null, null, 0, true, null, false, 220, null);
        }
    }

    @Override // X.C0FUP
    public final void LIZIZ(final View view) {
        ServiceAccount serviceAccount;
        List<Subcategory> subcategoryList;
        final Subcategory subcategory;
        String str;
        DuxButton duxButton;
        String str2;
        SubscribeChannel subscribeChannel;
        final NestedScrollView nestedScrollView;
        DuxButton duxButton2;
        SubscribeChannel subscribeChannel2;
        final NestedScrollView nestedScrollView2;
        DuxSwitch duxSwitch;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        SubscribePop subscribePop = this.LIZIZ.LIZ;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null && (subcategoryList = serviceAccount.getSubcategoryList()) != null && (subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) subcategoryList)) != null) {
            this.LIZJ = !C394760FTb.LIZJ(subcategory);
            Lazy lazy = CommonSubscribeOptimizeConfig.LIZIZ;
            if (((C0ERO) lazy.getValue()).LIZ() && !this.LIZJ) {
                C0FUG c0fug = new C0FUG(this.LIZ, this.LIZIZ);
                DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
                if (duxTextView != null) {
                    duxTextView.setText("为你推送以下内容");
                    if (!c0fug.LIZIZ.LIZLLL) {
                        C395020FUb.LIZ.getClass();
                        C395020FUb.LIZ(duxTextView);
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zdx);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    if (!c0fug.LIZIZ.LIZLLL && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.zdz)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.color.LineReverse2);
                    }
                    DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.zd7);
                    if (duxTextView2 != null) {
                        duxTextView2.setText(subcategory.getName());
                        int i = C0FUK.LIZJ;
                        IMExtKt.LJIILL(duxTextView2, i);
                        IMExtKt.setBottomMargin(duxTextView2, i);
                        if (!c0fug.LIZIZ.LIZLLL) {
                            C395020FUb.LIZ.getClass();
                            C395020FUb.LIZ(duxTextView2);
                        }
                    }
                    if (c0fug.LIZIZ.LIZLLL) {
                        duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.zd4);
                    } else {
                        duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, R.id.zd5);
                    }
                    if (duxSwitch != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxSwitch);
                        duxSwitch.setEnabled(true);
                        duxSwitch.setClickable(true);
                        duxSwitch.setChecked(C394760FTb.LIZJ(subcategory));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.0FTy
                            @Override // android.widget.CompoundButton.OnCheckedChangeListener
                            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                                SubscribeStatus subscribeStatus;
                                if (z) {
                                    subscribeStatus = SubscribeStatus.SUB;
                                } else {
                                    subscribeStatus = SubscribeStatus.UN_SUB;
                                }
                                List<SubscribeChannel> channelList = subcategory.getChannelList();
                                if (channelList != null) {
                                    Iterator<T> it = channelList.iterator();
                                    while (it.hasNext()) {
                                        ((SubscribeChannel) it.next()).setSubStatus(subscribeStatus.getValue());
                                    }
                                }
                            }
                        });
                    }
                }
                List<SubscribeChannel> channelList = subcategory.getChannelList();
                if (channelList != null && (subscribeChannel2 = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) channelList)) != null) {
                    SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpz);
                    if (smartImageView != null) {
                        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                        builderNewBuilder.cornersRadius(C0FUK.LIZIZ);
                        smartImageView.setCircleOptions(builderNewBuilder.build());
                        C395020FUb c395020FUb = C395020FUb.LIZ;
                        boolean z = c0fug.LIZIZ.LIZLLL;
                        c395020FUb.getClass();
                        C395020FUb.LJFF(smartImageView, z);
                        String iconUrl = subscribeChannel2.getIconUrl();
                        c0fug.LIZIZ.getClass();
                        C395020FUb.LIZJ(smartImageView, iconUrl, "common_subscribe_popup");
                    }
                    DuxTextView duxTextView3 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1wl_res_0x7f0ab550);
                    if (duxTextView3 != null) {
                        duxTextView3.setText(subscribeChannel2.getTextDesc());
                        if (!c0fug.LIZIZ.LIZLLL) {
                            C395020FUb.LIZ.getClass();
                            C395020FUb.LIZ(duxTextView3);
                        }
                    }
                    if (c0fug.LIZIZ.LJI && (nestedScrollView2 = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr_)) != null) {
                        TimonTransmit.android_view_View_post(nestedScrollView2, new Runnable() { // from class: X.0FUM
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (nestedScrollView2.canScrollVertically(1)) {
                                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzc);
                                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                        ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                    }
                                    nestedScrollView2.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: X.0FUO
                                        @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                                        public final void onScrollChange(NestedScrollView v, int i2, int i3, int i4, int i5) {
                                            Intrinsics.checkNotNullParameter(v, "v");
                                            if (v.canScrollVertically(1)) {
                                                View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                                if (view2 != null) {
                                                    ViewExtensionsKt.LJIIIIZZ(view2);
                                                    return;
                                                }
                                                return;
                                            }
                                            View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                            if (view3 == null) {
                                                return;
                                            }
                                            ViewExtensionsKt.makeGone(view3);
                                        }
                                    });
                                }
                            }
                        });
                    }
                }
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl__res_0x7f0a157d);
                if (textView != null) {
                    textView.setText("确认");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS45S0100000_8(c0fug, 14));
                }
                DuxButton duxButton3 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnr);
                c0fug.LIZJ = duxButton3;
                if (duxButton3 != null) {
                    duxButton3.setText("取消");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS45S0100000_8(c0fug, 15));
                    if (!c0fug.LIZIZ.LIZLLL && (duxButton2 = c0fug.LIZJ) != null) {
                        C395020FUb.LIZ.getClass();
                        C395020FUb.LIZIZ(duxButton2);
                        return;
                    }
                    return;
                }
                return;
            }
            DuxTextView duxTextView4 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
            if (duxTextView4 != null) {
                duxTextView4.setText(subcategory.getSubcategoryDesc());
                if (!this.LIZIZ.LIZLLL) {
                    C395020FUb.LIZ.getClass();
                    C395020FUb.LIZ(duxTextView4);
                }
            }
            List<SubscribeChannel> channelList2 = subcategory.getChannelList();
            if (channelList2 != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) channelList2)) != null) {
                SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpz);
                if (smartImageView2 != null) {
                    CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
                    builderNewBuilder2.cornersRadius(C0FUK.LIZIZ);
                    smartImageView2.setCircleOptions(builderNewBuilder2.build());
                    C395020FUb c395020FUb2 = C395020FUb.LIZ;
                    boolean z2 = this.LIZIZ.LIZLLL;
                    c395020FUb2.getClass();
                    C395020FUb.LJFF(smartImageView2, z2);
                    String iconUrl2 = subscribeChannel.getIconUrl();
                    this.LIZIZ.getClass();
                    C395020FUb.LIZJ(smartImageView2, iconUrl2, "common_subscribe_popup");
                }
                DuxTextView duxTextView5 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1wl_res_0x7f0ab550);
                if (duxTextView5 != null) {
                    duxTextView5.setText(subscribeChannel.getTextDesc());
                    if (!this.LIZIZ.LIZLLL) {
                        C395020FUb.LIZ.getClass();
                        C395020FUb.LIZ(duxTextView5);
                    }
                }
                if (((C0ERO) lazy.getValue()).LIZ() && this.LIZIZ.LJI && (nestedScrollView = (NestedScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr_)) != null) {
                    TimonTransmit.android_view_View_post(nestedScrollView, new Runnable() { // from class: X.0FUL
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (nestedScrollView.canScrollVertically(1)) {
                                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wzc);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                    ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                                }
                                nestedScrollView.setOnScrollChangeListener(new NestedScrollView.OnScrollChangeListener() { // from class: X.0FUN
                                    @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                                    public final void onScrollChange(NestedScrollView v, int i2, int i3, int i4, int i5) {
                                        Intrinsics.checkNotNullParameter(v, "v");
                                        if (v.canScrollVertically(1)) {
                                            View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                            if (view2 != null) {
                                                ViewExtensionsKt.LJIIIIZZ(view2);
                                                return;
                                            }
                                            return;
                                        }
                                        View view3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                                        if (view3 == null) {
                                            return;
                                        }
                                        ViewExtensionsKt.makeGone(view3);
                                    }
                                });
                            }
                        }
                    });
                }
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl__res_0x7f0a157d);
            if (textView2 != null) {
                if (this.LIZJ) {
                    str2 = "允许";
                } else {
                    str2 = "保持订阅";
                }
                textView2.setText(str2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS45S0100000_8(this, 12));
            }
            DuxButton duxButton4 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnr);
            this.LIZLLL = duxButton4;
            if (duxButton4 != null) {
                if (this.LIZJ) {
                    str = "拒绝";
                } else {
                    str = "取消订阅";
                }
                duxButton4.setText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton4, new ACListenerS45S0100000_8(this, 13));
                if (!this.LIZIZ.LIZLLL && (duxButton = this.LIZLLL) != null) {
                    C395020FUb.LIZ.getClass();
                    C395020FUb.LIZIZ(duxButton);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlyCardPopPanelPresenter(C0FUQ panelContext, C0FUV panelParams) {
        super(panelContext, panelParams);
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, com.bytedance.dux.toast.PopupToast] */
    public final void LIZJ(final SubscribeStatus subscribeStatus, final String str) {
        ServiceAccount serviceAccount;
        Subcategory subcategory;
        List<SubscribeChannel> channelList;
        SubscribeChannel subscribeChannel;
        SubscribePop subscribePop = this.LIZIZ.LIZ;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null) {
            List<Subcategory> subcategoryList = serviceAccount.getSubcategoryList();
            if (subcategoryList != null && (subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) subcategoryList)) != null && (channelList = subcategory.getChannelList()) != null && (subscribeChannel = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) channelList)) != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new C390150FBi(subcategory.getId(), subcategory.getName(), subscribeChannel.getId(), subscribeStatus.getValue()));
                if (arrayList != null && !arrayList.isEmpty()) {
                    final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    objectRef.element = DuxToastV2.LJ(DuxToastV2.INSTANCE, this.LIZ.LIZ(), null, true, true, null, 50);
                    CommonSubscribePanelTask commonSubscribePanelTask = this.LIZIZ.LIZJ;
                    if (commonSubscribePanelTask != null) {
                        commonSubscribePanelTask.LJ(new ALambdaS892S0100000_8(objectRef, (Ref.ObjectRef<PointerHoverIconModifierNode>) 161));
                    }
                    final C390130FBg c390130FBg = new C390130FBg(null, null, serviceAccount.getId(), arrayList, 6);
                    CommonSubscribeApi.LJ(c390130FBg, new InterfaceC390170FBk<BaseResponse>() { // from class: X.0FUF
                        @Override // X.InterfaceC390170FBk
                        public final void onFailure(Throwable th) {
                            IDuxToastOperation iDuxToastOperation = objectRef.element;
                            if (iDuxToastOperation != null) {
                                iDuxToastOperation.dismiss();
                            }
                            objectRef.element = null;
                            this.LIZLLL();
                        }

                        @Override // X.InterfaceC390170FBk
                        public final void onSuccess(BaseResponse baseResponse) {
                            CommonSubscribePanelTask commonSubscribePanelTask2;
                            String str2;
                            ServiceAccount serviceAccount2;
                            List<Subcategory> subcategoryList2;
                            Subcategory subcategory2;
                            List<SubscribeChannel> channelList2;
                            SubscribeChannel subscribeChannel2;
                            BaseResponse baseResponse2 = baseResponse;
                            IDuxToastOperation iDuxToastOperation = objectRef.element;
                            if (iDuxToastOperation != null) {
                                iDuxToastOperation.dismiss();
                            }
                            objectRef.element = null;
                            boolean z = true;
                            if (baseResponse2 != null && baseResponse2.status_code == 0) {
                                OnlyCardPopPanelPresenter onlyCardPopPanelPresenter = this;
                                C390130FBg c390130FBg2 = c390130FBg;
                                SubscribeStatus subscribeStatus2 = subscribeStatus;
                                String str3 = str;
                                CommonSubscribePanelTask commonSubscribePanelTask3 = onlyCardPopPanelPresenter.LIZIZ.LIZJ;
                                if ((commonSubscribePanelTask3 == null || commonSubscribePanelTask3.LIZIZ()) && ((commonSubscribePanelTask2 = onlyCardPopPanelPresenter.LIZIZ.LIZJ) == null || !commonSubscribePanelTask2.LIZJ())) {
                                    z = false;
                                }
                                SubscribePop subscribePop2 = onlyCardPopPanelPresenter.LIZIZ.LIZ;
                                if (subscribePop2 != null && (serviceAccount2 = subscribePop2.getServiceAccount()) != null && (subcategoryList2 = serviceAccount2.getSubcategoryList()) != null && (subcategory2 = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) subcategoryList2)) != null && (channelList2 = subcategory2.getChannelList()) != null && (subscribeChannel2 = (SubscribeChannel) CollectionsKt___CollectionsKt.firstOrNull((List) channelList2)) != null) {
                                    subscribeChannel2.setSubStatus(subscribeStatus2.getValue());
                                }
                                onlyCardPopPanelPresenter.LIZ.LIZJ().Yk1().setValue(c390130FBg2);
                                onlyCardPopPanelPresenter.LIZ.LIZJ().Zk1().setValue(str3);
                                if (z) {
                                    DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                                    FragmentActivity fragmentActivityLIZ = onlyCardPopPanelPresenter.LIZ.LIZ();
                                    if (C394760FTb.LJ(Integer.valueOf(subscribeStatus2.getValue()))) {
                                        str2 = "订阅成功";
                                    } else {
                                        str2 = "取消订阅成功";
                                    }
                                    DuxToastV2.makeShowSystemToast$default(duxToastV2, fragmentActivityLIZ, str2, null, null, 0, true, null, false, 220, null);
                                    return;
                                }
                                return;
                            }
                            this.LIZLLL();
                        }
                    });
                    return;
                }
            }
            LIZLLL();
        }
    }
}
