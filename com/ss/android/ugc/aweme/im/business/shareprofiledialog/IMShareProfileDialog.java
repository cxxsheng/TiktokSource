package com.ss.android.ugc.aweme.im.business.shareprofiledialog;

import X.AbstractC1846960y3P;
import X.C1320404zP;
import X.C1722270uoI;
import X.C1744080vNT;
import X.C1843830xyM;
import X.C1847100y3d;
import X.C1847120y3f;
import X.C1DEC;
import X.InterfaceC1266504qi;
import X.InterfaceC1512505pI;
import X.InterfaceC502450JgO;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS73S0100000_36;
import Y.AConsumerS123S0100000_36;
import Y.ASListenerS0S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.aweme.im.platform.host.model.pad.IMPadComponent;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileDialog;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileSearchView;
import com.ss.android.ugc.aweme.im.business.shareprofiledialog.IMShareProfileViewModel;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.PadBubbleDialogAnchorConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes31.dex */
public final class IMShareProfileDialog extends BottomSheetDialogFragment {
    public static final C1722270uoI Companion = new C1722270uoI();
    public BottomSheetBehavior<View> behavior;
    public String conversationId;
    public final DataType dataType = DataType.SEARCH;
    public HashMap<String, String> extra;
    public IMShareProfileModel followingModel;
    public View rootView;
    public IMShareProfileModel searchModel;

    @JvmStatic
    public static final IMShareProfileDialog newInstance(String str, HashMap<String, String> map) {
        Companion.getClass();
        return C1722270uoI.LIZ(str, map);
    }

    public final class InnerDialog extends BottomSheetDialog implements IMPadComponent {
        public Object handle;
        public final /* synthetic */ IMShareProfileDialog this$0;

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public void executePadAdaptOperation() {
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public float getPadAdaptContentPaddingTop() {
            return 6.0f;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public int getPadAdaptMaxHeight(float f, float f2) {
            return -1;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public PadBubbleDialogAnchorConfig getPadBubbleAnchorConfig() {
            return null;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public Object getPointer() {
            return this;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public boolean isNeedTopBar() {
            return true;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public Object getHandle() {
            return this.handle;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public IMPadComponent.Type type() {
            return IMPadComponent.Type.IPadDialogAdapter;
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public C1DEC getPadAdaptDialogConfig() {
            return new C1DEC(0, null, true, 991);
        }

        @Override // android.app.Dialog, android.view.Window.Callback
        public void onDetachedFromWindow() {
            PlatformAbility.LIZIZ.getPad().LJIILL(this);
        }

        @Override // com.aweme.im.platform.host.model.pad.IMPadComponent
        public void setHandle(Object obj) {
            this.handle = obj;
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
        public void onCreate(Bundle bundle) {
            super.onCreate(bundle);
            View viewFindViewById = getDelegate().findViewById(R.id.ehu);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.transparent));
                IMShareProfileDialog iMShareProfileDialog = this.this$0;
                iMShareProfileDialog.setBehavior(BottomSheetBehavior.from(viewFindViewById));
                BottomSheetBehavior<View> behavior = iMShareProfileDialog.getBehavior();
                if (behavior != null) {
                    behavior.setState(3);
                }
            }
            Window window = getWindow();
            if (window != null) {
                window.setGravity(80);
                window.getAttributes().gravity = 80;
            }
            PlatformAbility.LIZIZ.getPad().LJIIL(this);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InnerDialog(IMShareProfileDialog iMShareProfileDialog, Context context, int i) {
            super(context, i);
            Intrinsics.checkNotNullParameter(context, "context");
            this.this$0 = iMShareProfileDialog;
        }
    }

    public final BottomSheetBehavior<View> getBehavior() {
        return this.behavior;
    }

    public final DataType getDataType() {
        return this.dataType;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1744080vNT.LJ(this, LinkScene.SHARE_USER_PROFILE);
    }

    public final class IMShareProfileModel implements InterfaceC1512505pI {
        public final DataType a;
        public final View b;
        public final C1843830xyM c;
        public final DmtStatusView d;
        public String e;
        public IMShareProfileViewModel f;
        public Disposable g;
        public final /* synthetic */ IMShareProfileDialog h;

        public final void LIZ() {
            if (this.b.getVisibility() != 8) {
                this.b.setVisibility(8);
            }
            C1843830xyM c1843830xyM = this.c;
            if (c1843830xyM.z.isNestedScrollingEnabled()) {
                c1843830xyM.z.setNestedScrollingEnabled(false);
            }
        }

        public final void LIZIZ() {
            MutableLiveData<C1847120y3f> mutableLiveData;
            ViewModel viewModel = new ViewModelProvider(this.h).get((Class<ViewModel>) IMShareProfileViewModel.class);
            IMShareProfileDialog iMShareProfileDialog = this.h;
            IMShareProfileViewModel iMShareProfileViewModel = (IMShareProfileViewModel) viewModel;
            DataType type = this.a;
            iMShareProfileViewModel.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            int i = C1847100y3d.LIZ[type.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    mutableLiveData = iMShareProfileViewModel.c;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                mutableLiveData = iMShareProfileViewModel.a;
            }
            if (mutableLiveData != null) {
                mutableLiveData.observe(iMShareProfileDialog, new C1320404zP(new ALambdaS920S0100000_36(this, 144)));
            }
            this.f = iMShareProfileViewModel;
        }

        @Override // X.InterfaceC1512505pI
        public final void loadMore() {
            InterfaceC502450JgO interfaceC502450JgO;
            MutableLiveData<C1847120y3f> mutableLiveData;
            Observable observableLoadMore;
            Observable observableSubscribeOn;
            Observable observableObserveOn;
            Disposable disposableSubscribe;
            IMShareProfileViewModel iMShareProfileViewModel = this.f;
            if (iMShareProfileViewModel != null) {
                DataType type = this.a;
                Intrinsics.checkNotNullParameter(type, "type");
                int[] iArr = C1847100y3d.LIZ;
                int i = iArr[type.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        interfaceC502450JgO = iMShareProfileViewModel.d;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    interfaceC502450JgO = iMShareProfileViewModel.b;
                }
                int i2 = iArr[type.ordinal()];
                if (i2 != 1) {
                    if (i2 == 2) {
                        mutableLiveData = iMShareProfileViewModel.c;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    mutableLiveData = iMShareProfileViewModel.a;
                }
                C1847120y3f value = mutableLiveData.getValue();
                C1847120y3f c1847120y3fLIZ = null;
                if (value != null) {
                    c1847120y3fLIZ = C1847120y3f.LIZ(value, IMShareProfileDataState.LOADING_MORE);
                }
                mutableLiveData.setValue(c1847120y3fLIZ);
                if (interfaceC502450JgO != null && (observableLoadMore = interfaceC502450JgO.loadMore()) != null && (observableSubscribeOn = observableLoadMore.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(iMShareProfileViewModel, (IMShareProfileViewModel) mutableLiveData, (MutableLiveData<C1847120y3f>) 22), 17), new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(mutableLiveData, (MutableLiveData<C1847120y3f>) 145), 17))) != null) {
                    IMExtKt.autoDispose(disposableSubscribe, this.h);
                }
            }
        }

        public IMShareProfileModel(IMShareProfileDialog iMShareProfileDialog, DataType dataType, View parentView, C1843830xyM adapter, DmtStatusView dmtStatusView) {
            Intrinsics.checkNotNullParameter(dataType, "dataType");
            Intrinsics.checkNotNullParameter(parentView, "parentView");
            Intrinsics.checkNotNullParameter(adapter, "adapter");
            this.h = iMShareProfileDialog;
            this.a = dataType;
            this.b = parentView;
            this.c = adapter;
            this.d = dmtStatusView;
            this.e = "";
        }
    }

    private final void initData() {
        Disposable disposableZk1;
        IMShareProfileModel iMShareProfileModel = this.searchModel;
        if (iMShareProfileModel != null) {
            iMShareProfileModel.LIZ();
        }
        IMShareProfileModel iMShareProfileModel2 = this.followingModel;
        if (iMShareProfileModel2 != null) {
            iMShareProfileModel2.e = "";
            IMShareProfileViewModel iMShareProfileViewModel = iMShareProfileModel2.f;
            if (iMShareProfileViewModel != null && (disposableZk1 = iMShareProfileViewModel.Zk1(iMShareProfileModel2.a, "")) != null) {
                IMExtKt.autoDispose(disposableZk1, iMShareProfileModel2.h);
            }
        }
    }

    public final void setBehavior(BottomSheetBehavior<View> bottomSheetBehavior) {
        this.behavior = bottomSheetBehavior;
    }

    private final void initView(View view) {
        initClick(view);
        initRecycleViewAndModel(view);
    }

    private final void fixPeekHeight(View view) {
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0xyT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int measuredHeight;
                BottomSheetBehavior<View> behavior = this.a.getBehavior();
                if (behavior != null) {
                    View view2 = this.a.getView();
                    if (view2 != null) {
                        measuredHeight = view2.getMeasuredHeight();
                    } else {
                        measuredHeight = 0;
                    }
                    behavior.setPeekHeight(measuredHeight);
                }
            }
        });
    }

    private final void initListener(final View view) {
        IMShareProfileSearchView iMShareProfileSearchView = (IMShareProfileSearchView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w98);
        if (iMShareProfileSearchView != null) {
            iMShareProfileSearchView.setSearchListener(new InterfaceC1266504qi() { // from class: X.0y3c
                @Override // X.InterfaceC1266504qi
                public final void LIZIZ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // X.InterfaceC1266504qi
                public final void LIZJ(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // X.InterfaceC1266504qi
                public final void LIZLLL(CharSequence s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // X.InterfaceC1266504qi
                public final void onTextChanged(CharSequence s) {
                    Intrinsics.checkNotNullParameter(s, "s");
                }

                @Override // X.InterfaceC1266504qi
                public final boolean LIZ(int i) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    if (i == 66) {
                        View view2 = view;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.w98);
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                        }
                        IMShareProfileSearchView iMShareProfileSearchView2 = (IMShareProfileSearchView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        if (iMShareProfileSearchView2 != null) {
                            iMShareProfileSearchView2.LIZ();
                            return true;
                        }
                        return true;
                    }
                    return false;
                }

                @Override // X.InterfaceC1266504qi
                public final void LJ(boolean z) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    if (z) {
                        View view2 = view;
                        if (view2 != null) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c1s);
                        }
                        LJFF(0.0f, 1.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        return;
                    }
                    View view3 = view;
                    if (view3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.c1s);
                    }
                    LJFF(1.0f, 0.0f, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                }

                @Override // X.InterfaceC1266504qi
                public final void afterTextChanged(Editable editable) {
                    String str;
                    Disposable disposableZk1;
                    if (editable != null && editable.length() != 0) {
                        IMShareProfileDialog.IMShareProfileModel iMShareProfileModel = this.followingModel;
                        if (iMShareProfileModel != null) {
                            iMShareProfileModel.LIZ();
                        }
                        IMShareProfileDialog.IMShareProfileModel iMShareProfileModel2 = this.searchModel;
                        if (iMShareProfileModel2 != null) {
                            if (iMShareProfileModel2.b.getVisibility() != 0) {
                                iMShareProfileModel2.b.setVisibility(0);
                            }
                            C1843830xyM c1843830xyM = iMShareProfileModel2.c;
                            if (!c1843830xyM.z.isNestedScrollingEnabled()) {
                                c1843830xyM.z.setNestedScrollingEnabled(true);
                            }
                        }
                        IMShareProfileDialog.IMShareProfileModel iMShareProfileModel3 = this.searchModel;
                        if (iMShareProfileModel3 != null) {
                            String string = editable.toString();
                            if (string == null) {
                                str = "";
                            } else {
                                str = string;
                            }
                            iMShareProfileModel3.e = str;
                            IMShareProfileViewModel iMShareProfileViewModel = iMShareProfileModel3.f;
                            if (iMShareProfileViewModel != null && (disposableZk1 = iMShareProfileViewModel.Zk1(iMShareProfileModel3.a, string)) != null) {
                                IMExtKt.autoDispose(disposableZk1, iMShareProfileModel3.h);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    IMShareProfileDialog.IMShareProfileModel iMShareProfileModel4 = this.followingModel;
                    if (iMShareProfileModel4 != null) {
                        if (iMShareProfileModel4.b.getVisibility() != 0) {
                            iMShareProfileModel4.b.setVisibility(0);
                        }
                        C1843830xyM c1843830xyM2 = iMShareProfileModel4.c;
                        if (!c1843830xyM2.z.isNestedScrollingEnabled()) {
                            c1843830xyM2.z.setNestedScrollingEnabled(true);
                        }
                    }
                    IMShareProfileDialog.IMShareProfileModel iMShareProfileModel5 = this.searchModel;
                    if (iMShareProfileModel5 == null) {
                        return;
                    }
                    iMShareProfileModel5.LIZ();
                }

                public static void LJFF(float f, float f2, View view2) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f, f2);
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(view2, 174));
                    valueAnimatorOfFloat.setDuration(300L);
                    valueAnimatorOfFloat.start();
                }
            });
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new InnerDialog(this, contextRequireContext, PlatformAbility.LIZIZ.getPad().LJIIIIZZ(R.style.__res_0x7f12089d, true));
    }

    private final void initClick(View view) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.close), new ACListenerS40S0100000_2(this, 2521));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c1s), new ACListenerS40S0100000_2(view, 2522));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        HashMap<String, String> map = null;
        if (arguments != null) {
            string = arguments.getString("key_conversationId");
        } else {
            string = null;
        }
        this.conversationId = string;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable = arguments2.getSerializable("key_extry");
        } else {
            serializable = null;
        }
        if (serializable instanceof HashMap) {
            map = (HashMap) serializable;
        }
        this.extra = map;
        C1744080vNT.LIZ(this, this.conversationId, LinkScene.SHARE_USER_PROFILE);
    }

    private final void initRecycleViewAndModel(View view) {
        String str = this.conversationId;
        if (str == null) {
            return;
        }
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tc9);
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS0S0100000_2(view, 4));
            C1843830xyM c1843830xyM = new C1843830xyM(str, this, recyclerView, this.extra);
            c1843830xyM.setShowFooter(false);
            IMShareProfileModel iMShareProfileModel = new IMShareProfileModel(this, DataType.SEARCH, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfy), c1843830xyM, (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xf__res_0x7f0a9969));
            initStatusView(iMShareProfileModel, (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xf__res_0x7f0a9969));
            iMShareProfileModel.LIZIZ();
            c1843830xyM.o = iMShareProfileModel;
            this.searchModel = iMShareProfileModel;
            recyclerView.setAdapter(c1843830xyM);
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        }
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jff);
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS0S0100000_2(view, 5));
            C1843830xyM c1843830xyM2 = new C1843830xyM(str, this, recyclerView2, this.extra);
            c1843830xyM2.setShowFooter(false);
            IMShareProfileModel iMShareProfileModel2 = new IMShareProfileModel(this, DataType.FOLLOW, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jfj), c1843830xyM2, (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jfl));
            initStatusView(iMShareProfileModel2, (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jfl));
            iMShareProfileModel2.LIZIZ();
            c1843830xyM2.o = iMShareProfileModel2;
            this.followingModel = iMShareProfileModel2;
            recyclerView2.setAdapter(c1843830xyM2);
            recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
        }
    }

    private final DmtTextView createStatusTextView(Context context, int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(context, R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.TextSecondary));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    private final void initStatusView(IMShareProfileModel iMShareProfileModel, DmtStatusView dmtStatusView) {
        dmtStatusView.reset();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(requireContext());
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        builderCreateDefaultBuilder.setEmptyView(createStatusTextView(contextRequireContext, R.string.__res_0x7f114410));
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        DmtTextView dmtTextViewCreateStatusTextView = createStatusTextView(contextRequireContext2, R.string.__res_0x7f11440e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextViewCreateStatusTextView, new ACListenerS73S0100000_36(iMShareProfileModel, 21));
        builderCreateDefaultBuilder.setErrorView(dmtTextViewCreateStatusTextView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context context = getContext();
        if (context == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILL(context, new AbstractC1846960y3P() { // from class: X.0y3T
            @Override // X.AbstractC1846960y3P
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.AbstractC1846960y3P
            public final C1846730y32 LIZ(C1846740y33 fontMode) {
                Intrinsics.checkNotNullParameter(fontMode, "fontMode");
                return new C1846730y32(fontMode.LIZ, 1.0f);
            }
        }, true)), R.layout.__res_0x7f0d1c40, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        View rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        fixPeekHeight(rootView);
        View rootView2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView2, "getRootView(...)");
        initListener(rootView2);
        initData();
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
