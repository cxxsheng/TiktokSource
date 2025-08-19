package com.ss.android.ugc.aweme.feed.share.multiimage;

import X.C0G0D;
import X.C0LZK;
import X.C1273204rn;
import X.C2256591DDy;
import X.C410370FwG;
import X.C550920LcN;
import X.C550970LcS;
import X.InterfaceC2256481DDn;
import Y.ACListenerS26S0200000_13;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS50S0100000_13;
import Y.AConsumerS100S0100000_13;
import android.app.Activity;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.IntRange;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes6.dex */
public final class MultiImageSelectionDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public final Activity activity;
    public boolean allSelected;
    public final String enterFrom;
    public C0LZK eventManager;
    public final C550920LcN multiImageAdapter;
    public Function1<? super List<ImageUrlStruct>, Unit> onSaveListener;
    public Function1<? super Integer, Unit> onSingleSelectListener;
    public final MultiImageSelectionDialogType type;
    public boolean viewInitialized;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final MultiImageSelectionDialogType getType() {
        return this.type;
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return C1273204rn.LIZ();
    }

    /* renamed from: com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog$show$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends Lambda implements Function1<Integer, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            num.intValue();
            return Unit.INSTANCE;
        }
    }

    private final int filterLynxCard(List<ImageUrlStruct> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (list.get(i).imageType == 2) {
                list.remove(i);
                return i;
            }
        }
        return -1;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog$initViewsIfNeeded$4", f = "MultiImageSelectionDialog.kt", i = {}, l = {144}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.feed.share.multiimage.MultiImageSelectionDialog$initViewsIfNeeded$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MultiImageSelectionDialog.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                final MultiImageSelectionDialog multiImageSelectionDialog = MultiImageSelectionDialog.this;
                MutableStateFlow mutableStateFlow = multiImageSelectionDialog.multiImageAdapter.i;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0LQZ
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        multiImageSelectionDialog.onSingleSelectListener.invoke(Boxing.boxInt(((Number) obj2).intValue()));
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            throw new KotlinNothingValueException();
        }
    }

    public final List<ImageUrlStruct> getImageUrlsFromAweme(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (this.type == MultiImageSelectionDialogType.COLLECT_TO_EMOJI) {
            List<ImageUrlStruct> listFilterImageClips = PhotosService.LIZIZ.LJJJ().filterImageClips(aweme);
            if (listFilterImageClips == null) {
                return new ArrayList();
            }
            return listFilterImageClips;
        }
        return C0G0D.LIZIZ(aweme.images);
    }

    public final void refreshSaveBtnText(CharSequence charSequence, int i) {
        if (i > 0) {
            TextView textView = (TextView) findViewById(R.id.rm__res_0x7f0a74ae);
            if (textView != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append((Object) charSequence);
                sb.append('(');
                sb.append(i);
                sb.append(')');
                textView.setText(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((Object) charSequence);
                sb2.append('(');
                sb2.append(i);
                sb2.append(")张图片");
                textView.setContentDescription(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        TextView textView2 = (TextView) findViewById(R.id.rm__res_0x7f0a74ae);
        if (textView2 == null) {
            return;
        }
        textView2.setText(charSequence);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MultiImageSelectionDialog(String str, Activity activity, MultiImageSelectionDialogType type) {
        C0LZK c0lzk;
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(type, "type");
        this.enterFrom = str;
        this.activity = activity;
        this.type = type;
        int i = C550970LcS.LIZ[type.ordinal()];
        if (i != 1) {
            if (i == 2) {
                c0lzk = new C0LZK() { // from class: X.0lCP
                    @Override // X.C0LZK
                    public final void LIZ(String str2, boolean z) {
                        String str3;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                        if (z) {
                            str3 = "on";
                        } else {
                            str3 = "off";
                        }
                        eventMapBuilderNewBuilder.appendParam("check_status", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("select_all_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerCollectToEmoji", "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerCollectToEmoji", "mobSelectAllClick", "(Ljava/lang/String;Z)V", "0");
                    }

                    @Override // X.C0LZK
                    public final void LIZJ(String str2, boolean z) {
                        String str3;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                        if (z) {
                            str3 = "on";
                        } else {
                            str3 = "off";
                        }
                        eventMapBuilderNewBuilder.appendParam("check_status", str3);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("select_download_content", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerCollectToEmoji", "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerCollectToEmoji", "mobCheckboxClick", "(Ljava/lang/String;Z)V", "0");
                    }

                    @Override // X.C0LZK
                    public final void LIZIZ(int i2, Aweme aweme, boolean z) {
                        Intrinsics.checkNotNullParameter(aweme, "aweme");
                        Iterator<Integer> it = new IntRange(1, i2).iterator();
                        while (it.hasNext()) {
                            ((IntIterator) it).nextInt();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "feed");
                            eventMapBuilderNewBuilder.appendParam("emoji_type", "original");
                            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, UGCMonitor.EVENT_COMMENT);
                            eventMapBuilderNewBuilder.appendParam("enter_method", "pic_pub");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("favorite_emoji", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerCollectToEmoji", "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerCollectToEmoji", "mobConfirmClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZILjava/lang/String;)V", "0");
                        }
                    }
                };
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            c0lzk = new C0LZK() { // from class: X.0lCO
                @Override // X.C0LZK
                public final void LIZ(String str2, boolean z) {
                    String str3;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    if (z) {
                        str3 = "checked";
                    } else {
                        str3 = "unchecked";
                    }
                    eventMapBuilderNewBuilder.appendParam("check_status", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("select_all_photo", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerSave", "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerSave", "mobSelectAllClick", "(Ljava/lang/String;Z)V", "0");
                }

                @Override // X.C0LZK
                public final void LIZJ(String str2, boolean z) {
                    String str3;
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    if (z) {
                        str3 = "checked";
                    } else {
                        str3 = "unchecked";
                    }
                    eventMapBuilderNewBuilder.appendParam("check_status", str3);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("select_download_content", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerSave", "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerSave", "mobCheckboxClick", "(Ljava/lang/String;Z)V", "0");
                }

                @Override // X.C0LZK
                public final void LIZIZ(int i2, Aweme aweme, boolean z) {
                    String uid;
                    int i3;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    EventMapBuilder eventMapBuilder = new EventMapBuilder();
                    eventMapBuilder.appendParam("group_id", aweme.getAid());
                    User author = aweme.getAuthor();
                    if (author != null) {
                        uid = author.getUid();
                    } else {
                        uid = null;
                    }
                    eventMapBuilder.appendParam("author_id", uid);
                    eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
                    if (z) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    eventMapBuilder.appendParam("if_select_all", i3);
                    eventMapBuilder.appendParam("pic_cnt", i2);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("select_to_download", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerSave", "com.ss.android.ugc.aweme.feed.share.multiimage.EventManagerSave", "mobConfirmClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ZILjava/lang/String;)V", "0");
                }
            };
        }
        this.eventManager = c0lzk;
        this.multiImageAdapter = new C550920LcN(activity, this.eventManager, CollectionsKt__CollectionsKt.emptyList(), str);
        this.onSaveListener = AFLambdaS362S0000000_9.get$arr$(136);
        this.onSingleSelectListener = AFLambdaS365S0000000_12.get$arr$(273);
    }

    private final void initViewsIfNeeded(CharSequence charSequence, CharSequence charSequence2, Aweme aweme) {
        if (this.viewInitialized) {
            return;
        }
        setContentView(this.activity.getLayoutInflater().inflate(R.layout.__res_0x7f0d33bc, (ViewGroup) null), new ViewGroup.LayoutParams(-1, (int) TypedValue.applyDimension(1, 260.0f, this.activity.getResources().getDisplayMetrics())));
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null) {
            viewFindViewById.setBackgroundColor(0);
        }
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.rm7);
        recyclerView.setLayoutManager(new LinearLayoutManager(this.activity, 0, false));
        recyclerView.setAdapter(this.multiImageAdapter);
        this.multiImageAdapter.f.subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(this, charSequence2, 35), 29), new AConsumerS100S0100000_13((Function1) AFLambdaS356S0000000_4.get$arr$(318), 29));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new AnonymousClass4(null), 3, null);
        ((CompoundButton) findViewById(R.id.rm__res_0x7f0a74af)).setButtonDrawable(this.activity.getResources().getDrawable(R.drawable.__res_0x7f085a26));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.rm__res_0x7f0a74af), new ACListenerS50S0100000_13(this, 96));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.rm8), new ACListenerS40S0100000_2(this, 2127));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.rm__res_0x7f0a74ae), new ACListenerS26S0200000_13(this, aweme, 23));
        this.viewInitialized = true;
        TextView textView = (TextView) findViewById(R.id.rna);
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    public final void show(Aweme aweme, List<Integer> list, Function1<? super List<ImageUrlStruct>, Unit> onSaveListener, Function1<? super Integer, Unit> onSingleSelectListener) {
        CharSequence text;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(onSaveListener, "onSaveListener");
        Intrinsics.checkNotNullParameter(onSingleSelectListener, "onSingleSelectListener");
        if (PhotosService.LIZIZ.LJJJ().isSlides(aweme)) {
            text = this.activity.getText(R.string.__res_0x7f1181a7);
        } else {
            text = this.activity.getText(R.string.__res_0x7f1181a5);
        }
        Intrinsics.checkNotNull(text);
        CharSequence text2 = this.activity.getText(R.string.__res_0x7f11816b);
        Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
        show(text, text2, aweme, list, onSaveListener, onSingleSelectListener);
    }

    public final void show(CharSequence title, CharSequence btnStr, Aweme aweme, List<Integer> list, Function1<? super List<ImageUrlStruct>, Unit> onSaveListener, Function1<? super Integer, Unit> onSingleSelectListener) {
        int iIntValue;
        RecyclerView recyclerView;
        Integer num;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(btnStr, "btnStr");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(onSaveListener, "onSaveListener");
        Intrinsics.checkNotNullParameter(onSingleSelectListener, "onSingleSelectListener");
        initViewsIfNeeded(title, btnStr, aweme);
        this.allSelected = false;
        this.onSaveListener = onSaveListener;
        this.onSingleSelectListener = onSingleSelectListener;
        List<ImageUrlStruct> imageUrls = CollectionsKt___CollectionsKt.toMutableList((Collection) getImageUrlsFromAweme(aweme));
        int iFilterLynxCard = filterLynxCard(imageUrls);
        C550920LcN c550920LcN = this.multiImageAdapter;
        c550920LcN.getClass();
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        ArrayList<ImageUrlStruct> arrayList = c550920LcN.d;
        arrayList.clear();
        arrayList.addAll(imageUrls);
        ((ArrayList) c550920LcN.j).clear();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int iIntValue2 = ((Number) it.next()).intValue();
                if (iIntValue2 != iFilterLynxCard) {
                    ((ArrayList) c550920LcN.j).add(Integer.valueOf(iIntValue2));
                }
            }
            Integer num2 = (Integer) CollectionsKt___CollectionsKt.lastOrNull((List) list);
            if (num2 != null) {
                c550920LcN.h.setValue(Integer.valueOf(num2.intValue()));
            }
        }
        c550920LcN.e.onNext(Integer.valueOf(((ArrayList) c550920LcN.j).size()));
        if (!C410370FwG.LIZ(list)) {
            if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            if (iIntValue != iFilterLynxCard && (recyclerView = (RecyclerView) findViewById(R.id.rm7)) != null) {
                Intrinsics.checkNotNull(list);
                recyclerView.scrollToPosition(list.get(0).intValue());
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }
}
