package com.ss.android.ugc.aweme.feed.danmaku.ui;

import X.C05RM;
import X.C0X97;
import X.C1262704q6;
import X.C1262904q8;
import X.C1280220jJJ;
import X.C398430Fd0;
import X.C830380Wb3;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIds;
import com.ss.android.ugc.aweme.feed.model.longvideo.VideoHighLightIdsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS71S0201000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class DanmakuPermissionPanel extends BottomSheetDialogFragment {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C0X97 Companion;
    public LinearLayout container;
    public List<C1262904q8> dataList;
    public Function1<? super Boolean, Unit> dismissAction;
    public Disposable disposable;
    public boolean mCallDismiss;
    public RecyclerView rlvItems;
    public DuxTextView title;
    public final C1280220jJJ awemeId$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ enterFrom$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ enterMethod$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public final C1280220jJJ isDisableChange$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(Boolean.class));
    public final C1280220jJJ titleText$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(String.class));
    public Function1<? super Integer, Unit> onItemClick = new ALambdaS904S0100000_20(this, 141);
    public final Function0<Unit> onFakeStatusChange = new ALambdaS851S0100000_20(this, 350);
    public final C1280220jJJ selectedIndex$delegate = new C1280220jJJ(Reflection.getOrCreateKotlinClass(Integer.class));
    public int dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#000000");
    public int dividerHeight = 3;
    public final C830380Wb3 userChangeListener = new C830380Wb3();
    public final MutableStateFlow<Pair<Boolean, String>> isForbiddenSetState = StateFlowKt.MutableStateFlow(TuplesKt.to(Boolean.FALSE, ""));

    private final String permissionStrOfIndex(int i) {
        return i != 0 ? i != 1 ? i != 2 ? i != 3 ? "" : "private" : "friend" : "fans" : "public";
    }

    @JvmStatic
    public static final DanmakuPermissionPanel show(String str, String str2, String str3, FragmentManager fragmentManager, String str4, int i, boolean z) {
        Companion.getClass();
        return C0X97.LIZ(str, str2, str3, fragmentManager, str4, i, z);
    }

    private final String getAwemeId() {
        return (String) this.awemeId$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final String getEnterFrom() {
        return (String) this.enterFrom$delegate.getValue(this, $$delegatedProperties[1]);
    }

    private final String getEnterMethod() {
        return (String) this.enterMethod$delegate.getValue(this, $$delegatedProperties[2]);
    }

    private final Integer getSelectedIndex() {
        return (Integer) this.selectedIndex$delegate.getValue(this, $$delegatedProperties[5]);
    }

    private final String getTitleText() {
        return (String) this.titleText$delegate.getValue(this, $$delegatedProperties[4]);
    }

    public final Boolean isDisableChange() {
        return (Boolean) this.isDisableChange$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.userChangeListener.LIZIZ();
    }

    public final void dismissByVerticalAnimation() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setWindowAnimations(R.style.__res_0x7f120797);
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0X98
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.dismiss();
            }
        });
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(DanmakuPermissionPanel.class, "awemeId", "getAwemeId()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(DanmakuPermissionPanel.class, "enterFrom", "getEnterFrom()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(DanmakuPermissionPanel.class, "enterMethod", "getEnterMethod()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        MutablePropertyReference1Impl mutablePropertyReference1Impl4 = new MutablePropertyReference1Impl(DanmakuPermissionPanel.class, "isDisableChange", "isDisableChange()Ljava/lang/Boolean;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl4);
        MutablePropertyReference1Impl mutablePropertyReference1Impl5 = new MutablePropertyReference1Impl(DanmakuPermissionPanel.class, "titleText", "getTitleText()Ljava/lang/String;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl5);
        MutablePropertyReference1Impl mutablePropertyReference1Impl6 = new MutablePropertyReference1Impl(DanmakuPermissionPanel.class, "selectedIndex", "getSelectedIndex()Ljava/lang/Integer;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl6);
        $$delegatedProperties = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3, mutablePropertyReference1Impl4, mutablePropertyReference1Impl5, mutablePropertyReference1Impl6};
        Companion = new C0X97();
    }

    private final void initData() {
        boolean z;
        boolean z2;
        boolean z3;
        ArrayList arrayList = new ArrayList();
        Integer selectedIndex = getSelectedIndex();
        boolean z4 = true;
        if (selectedIndex != null && selectedIndex.intValue() == 0 && !Intrinsics.areEqual(isDisableChange(), Boolean.TRUE)) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(new C1262904q8(0, "所有人", z));
        Integer selectedIndex2 = getSelectedIndex();
        if (selectedIndex2 != null && selectedIndex2.intValue() == 1 && !Intrinsics.areEqual(isDisableChange(), Boolean.TRUE)) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList.add(new C1262904q8(1, "仅粉丝", z2));
        Integer selectedIndex3 = getSelectedIndex();
        if (selectedIndex3 != null && selectedIndex3.intValue() == 2 && !Intrinsics.areEqual(isDisableChange(), Boolean.TRUE)) {
            z3 = true;
        } else {
            z3 = false;
        }
        arrayList.add(new C1262904q8(2, "仅互关朋友", z3));
        Integer selectedIndex4 = getSelectedIndex();
        if ((selectedIndex4 == null || selectedIndex4.intValue() != 3) && !Intrinsics.areEqual(isDisableChange(), Boolean.TRUE)) {
            z4 = false;
        }
        arrayList.add(new C1262904q8(3, "仅自己", z4));
        this.dataList = arrayList;
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass2(null), 2, null);
    }

    private final void initViews() {
        LinearLayout linearLayout;
        DuxTextView duxTextView;
        RecyclerView recyclerView;
        View view = getView();
        if (view != null) {
            linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.po__res_0x7f0a6876);
        } else {
            linearLayout = null;
        }
        this.container = linearLayout;
        View view2 = getView();
        if (view2 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.gmq);
        } else {
            duxTextView = null;
        }
        this.title = duxTextView;
        if (duxTextView != null) {
            String titleText = getTitleText();
            if (titleText == null) {
                titleText = "谁可以在该视频发弹幕";
            }
            duxTextView.setText(titleText);
        }
        View view3 = getView();
        if (view3 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.fmc);
        } else {
            recyclerView = null;
        }
        this.rlvItems = recyclerView;
        C1262704q6 c1262704q6 = new C1262704q6(this.dataList, new ALambdaS939S0100000_2(this, 39));
        RecyclerView recyclerView2 = this.rlvItems;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1262704q6);
        }
        RecyclerView recyclerView3 = this.rlvItems;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView4 = this.rlvItems;
        if (recyclerView4 != null) {
            recyclerView4.addItemDecoration(new C05RM(this.dividerColor, this.dividerHeight, 1));
        }
        View view4 = getView();
        if (view4 != null) {
            TimonTransmit.android_view_View_postDelayed(view4, new Runnable() { // from class: X.04lg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewFindViewById;
                    try {
                        Dialog dialog = this.a.getDialog();
                        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id.v9__res_0x7f0a9185)) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this.a, 2064));
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.ui.DanmakuPermissionPanel$initViews$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }, 500L);
        }
        FlowKt.launchIn(FlowKt.onEach(this.isForbiddenSetState, new C2430962(c1262704q6, null)), LifecycleOwnerKt.getLifecycleScope(this));
    }

    public final void setAwemeId(String str) {
        C1280220jJJ c1280220jJJ = this.awemeId$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[0];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setDisableChange(Boolean bool) {
        C1280220jJJ c1280220jJJ = this.isDisableChange$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[3];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, bool);
    }

    public final void setEnterFrom(String str) {
        C1280220jJJ c1280220jJJ = this.enterFrom$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[1];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setEnterMethod(String str) {
        C1280220jJJ c1280220jJJ = this.enterMethod$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[2];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    public final void setSelectedIndex(Integer num) {
        C1280220jJJ c1280220jJJ = this.selectedIndex$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[5];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, num);
    }

    public final void setTitleText(String str) {
        C1280220jJJ c1280220jJJ = this.titleText$delegate;
        KProperty<Object> kProperty = $$delegatedProperties[4];
        c1280220jJJ.getClass();
        C1280220jJJ.LIZIZ(this, kProperty, str);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        this.mCallDismiss = true;
        Function1<? super Boolean, Unit> function1 = this.dismissAction;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f12079d);
        Context context = getContext();
        if (context != null) {
            this.dividerColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.LineReverse2);
            this.dividerHeight = (int) UIUtils.dip2Px(getContext(), 0.5f);
        }
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel$initViews$2", f = "DanmakuPermissionPanel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel$initViews$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes54.dex */
    public static final class C2430962 extends SuspendLambda implements Function2<Pair<? extends Boolean, ? extends String>, Continuation<? super Unit>, Object> {
        public final /* synthetic */ C1262704q6 $listAdapter;
        public /* synthetic */ Object L$0;
        public int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2430962(C1262704q6 c1262704q6, Continuation<? super C2430962> continuation) {
            super(2, continuation);
            this.$listAdapter = c1262704q6;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C2430962 c2430962 = DanmakuPermissionPanel.this.new C2430962(this.$listAdapter, continuation);
            c2430962.L$0 = obj;
            return c2430962;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Pair<? extends Boolean, ? extends String> pair, Continuation<? super Unit> continuation) {
            return invoke2((Pair<Boolean, String>) pair, continuation);
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(Pair<Boolean, String> pair, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(pair, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C1262904q8 c1262904q8;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                boolean zBooleanValue = ((Boolean) ((Pair) this.L$0).getFirst()).booleanValue();
                DanmakuPermissionPanel.this.setDisableChange(Boxing.boxBoolean(zBooleanValue));
                DanmakuPermissionPanel.this.onFakeStatusChange.invoke();
                if (zBooleanValue) {
                    RecyclerView recyclerView = DanmakuPermissionPanel.this.rlvItems;
                    if (recyclerView != null) {
                        recyclerView.setAlpha(0.34f);
                    }
                    List<C1262904q8> list = DanmakuPermissionPanel.this.dataList;
                    if (list != null) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            ((C1262904q8) it.next()).LIZJ = false;
                        }
                    }
                    List<C1262904q8> list2 = DanmakuPermissionPanel.this.dataList;
                    if (list2 != null && (c1262904q8 = list2.get(3)) != null) {
                        c1262904q8.LIZJ = true;
                    }
                    this.$listAdapter.notifyDataSetChanged();
                } else {
                    RecyclerView recyclerView2 = DanmakuPermissionPanel.this.rlvItems;
                    if (recyclerView2 != null) {
                        recyclerView2.setAlpha(1.0f);
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    public final void mobPermissionSet(int i) {
        int iIntValue;
        Integer selectedIndex = getSelectedIndex();
        if (selectedIndex != null) {
            iIntValue = selectedIndex.intValue();
        } else {
            iIntValue = 0;
        }
        String strPermissionStrOfIndex = permissionStrOfIndex(iIntValue);
        String strPermissionStrOfIndex2 = permissionStrOfIndex(i);
        String awemeId = getAwemeId();
        String enterFrom = getEnterFrom();
        String enterMethod = getEnterMethod();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (enterFrom == null) {
            enterFrom = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        if (enterMethod == null) {
            enterMethod = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", enterMethod);
        if (awemeId == null) {
            awemeId = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", awemeId);
        if (strPermissionStrOfIndex == null) {
            strPermissionStrOfIndex = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_status", strPermissionStrOfIndex);
        if (strPermissionStrOfIndex2 == null) {
            strPermissionStrOfIndex2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("to_status", strPermissionStrOfIndex2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_danmaku_privacy", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "com.ss.android.ugc.aweme.feed.danmaku.utils.TrackUtils", "reportDanPermissionSet", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void requestPermissionChanged(int i) {
        long jLongValue;
        String highlightItemId;
        Long longOrNull;
        String awemeId = getAwemeId();
        Aweme awemeById = AwemeService.LJIJI().getAwemeById(awemeId);
        VideoHighLightIds videoHighLightIdsLIZ = VideoHighLightIdsKt.LIZ(awemeById);
        if (videoHighLightIdsLIZ != null) {
            awemeId = videoHighLightIdsLIZ.getParentAid();
        }
        DanmakuApi.LIZ.getClass();
        DanmakuApi danmakuApiLIZ = C398430Fd0.LIZ();
        if (awemeId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(awemeId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        String highlightAuthToken = null;
        if (videoHighLightIdsLIZ != null) {
            highlightItemId = videoHighLightIdsLIZ.getHighlightItemId();
            highlightAuthToken = videoHighLightIdsLIZ.getHighlightAuthToken();
        } else {
            highlightItemId = null;
        }
        this.disposable = danmakuApiLIZ.changeDanmakuPermission(jLongValue, i, highlightItemId, highlightAuthToken).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS71S0201000_20(awemeById, i, this, 1), 21), new AConsumerS107S0100000_20((Function1) new ALambdaS886S0100000_2(this, 217), 21));
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel$initData$2", f = "DanmakuPermissionPanel.kt", i = {}, l = {166}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel$initData$2, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return DanmakuPermissionPanel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r0 = r6.label
                r5 = 1
                if (r0 == 0) goto L14
                if (r0 != r5) goto Lc
                goto L29
            Lc:
                java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r1.<init>(r0)
                throw r1
            L14:
                kotlin.ResultKt.throwOnFailure(r7)
                X.0Fd0 r0 = com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi.LIZ     // Catch: java.lang.Throwable -> L32
                r0.getClass()     // Catch: java.lang.Throwable -> L32
                com.ss.android.ugc.aweme.feed.danmaku.DanmakuApi r0 = X.C398430Fd0.LIZ()     // Catch: java.lang.Throwable -> L32
                r6.label = r5     // Catch: java.lang.Throwable -> L32
                java.lang.Object r7 = r0.getDanmakuUserPrivilege(r6)     // Catch: java.lang.Throwable -> L32
                if (r7 != r1) goto L2c
                return r1
            L29:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L32
            L2c:
                com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuUserPrivilegeResp r7 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuUserPrivilegeResp) r7     // Catch: java.lang.Throwable -> L32
                kotlin.Result.m1866constructorimpl(r7)     // Catch: java.lang.Throwable -> L32
                goto L45
            L32:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.f.dan.ui.DanmakuPermissionPanel$initData$2"
                java.lang.String r2 = "invokeSuspend"
                java.lang.String r1 = "java/lang/Throwable"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                java.lang.Object r7 = kotlin.ResultKt.createFailure(r4)
                kotlin.Result.m1866constructorimpl(r7)
            L45:
                boolean r0 = kotlin.Result.m1873isSuccessimpl(r7)
                if (r0 == 0) goto L5c
                java.lang.StringBuilder r1 = new java.lang.StringBuilder
                java.lang.String r0 = "检查用户维度权限 "
                r1.<init>(r0)
                r1.append(r7)
                java.lang.String r0 = r1.toString()
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0)
            L5c:
                java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r7)
                if (r0 == 0) goto L65
                com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r0)
            L65:
                boolean r0 = kotlin.Result.m1872isFailureimpl(r7)
                r3 = 0
                if (r0 == 0) goto L6d
                r7 = r3
            L6d:
                com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuUserPrivilegeResp r7 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuUserPrivilegeResp) r7
                if (r7 == 0) goto L95
                int r0 = r7.status_code
                if (r0 == 0) goto L76
                r5 = 0
            L76:
                if (r5 == 0) goto L79
                r3 = r7
            L79:
                if (r3 == 0) goto L95
            L7b:
                com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel r0 = com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel.this
                kotlinx.coroutines.flow.MutableStateFlow<kotlin.Pair<java.lang.Boolean, java.lang.String>> r2 = r0.isForbiddenSetState
                boolean r0 = r3.LJJLIIIJLLLLLLLZ()
                java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
                java.lang.String r0 = r3.LJJLIIIJLJLI()
                kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
                r2.setValue(r0)
                kotlin.Unit r0 = kotlin.Unit.INSTANCE
                return r0
            L95:
                com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuUserPrivilegeResp r3 = new com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuUserPrivilegeResp
                r3.<init>()
                goto L7b
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuPermissionPanel.AnonymousClass2.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initData();
        initViews();
        this.userChangeListener.LIZ(new ALambdaS851S0100000_20(this, 351));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1149, viewGroup, false);
    }
}
