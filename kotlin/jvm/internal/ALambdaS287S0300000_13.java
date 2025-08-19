package kotlin.jvm.internal;

import X.AbstractActivityC763900Tr7;
import X.C0FF8;
import X.C0GRD;
import X.C0M9A;
import X.C0MAG;
import X.C0MFC;
import X.C0MLN;
import X.C0MXN;
import X.C1723450uqC;
import X.C20433414qf;
import X.C550240LbH;
import X.C560910LsU;
import X.C567770M8m;
import X.C567870M8w;
import X.C569160MDv;
import X.C569170MDw;
import X.C577040MdP;
import X.InterfaceC534800KrT;
import X.InterfaceC567620M7x;
import X.InterfaceC567820M8r;
import X.InterfaceC568000M9j;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.Config2AccessibilityDelegateGenerateProcessor;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.preview.internal.main.PreviewView;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryFactory;
import com.bytedance.creativex.mediaimport.repository.internal.main.DefaultMaterialRepositoryReleaser;
import com.bytedance.creativex.mediaimport.repository.internal.providers.DefaultMediaCursorProvider;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2FeedArchViewModel;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.monitor.C2FeedMonitor;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.ResumePlayComponent;
import com.ss.android.ugc.aweme.diary.ShareToDiaryBottomView;
import com.ss.android.ugc.aweme.ecommerce.im.choosemedia.ECommerceIMMediaChooseActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicMediaCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.punishfoldimage.BasicPunishFoldState;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.loader.tools.compat.DefaultIMAlbumIterator;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.OpenShootTogetherCardDetailDialog;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.sharebutton.ShareDairyButtonBottomView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes6.dex */
public class ALambdaS287S0300000_13 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(InterfaceC567620M7x interfaceC567620M7x, InterfaceC567620M7x<InterfaceC568000M9j> interfaceC567620M7x2, InterfaceC567820M8r interfaceC567820M8r, C567870M8w c567870M8w) {
        super(0);
        this.$t = c567870M8w;
        this.l0 = interfaceC567620M7x;
        this.l1 = interfaceC567620M7x2;
        this.l2 = interfaceC567820M8r;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(C0MXN c0mxn, C0MXN<C577040MdP<? extends BaseContent>> c0mxn2, Object obj, SmartImageView smartImageView) {
        super(0);
        this.$t = smartImageView;
        this.l2 = c0mxn;
        this.l0 = c0mxn2;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(ImageView imageView, Bitmap bitmap, AbstractActivityC763900Tr7 abstractActivityC763900Tr7, int i) {
        super(0);
        this.$t = i;
        this.l2 = imageView;
        this.l1 = bitmap;
        this.l0 = abstractActivityC763900Tr7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(DefaultMaterialRepositoryFactory defaultMaterialRepositoryFactory, DefaultMaterialRepositoryFactory defaultMaterialRepositoryFactory2, Function0<? extends Context> function0, Function1<? super C0GRD, C567770M8m> function1) {
        super(0);
        this.$t = function1;
        this.l2 = defaultMaterialRepositoryFactory;
        this.l0 = defaultMaterialRepositoryFactory2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(IDispatcher.EventType eventType, InterfaceC534800KrT interfaceC534800KrT, Long l, int i) {
        super(0);
        this.$t = i;
        this.l2 = eventType;
        this.l0 = interfaceC534800KrT;
        this.l1 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(C2ComposerImpl c2ComposerImpl, C2ComposerImpl c2ComposerImpl2, I i, IDispatcher.EventType eventType) {
        super(0);
        this.$t = eventType;
        this.l2 = c2ComposerImpl;
        this.l0 = c2ComposerImpl2;
        this.l1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(BasicMediaCellUI basicMediaCellUI, BasicMediaCellUI<S> basicMediaCellUI2, BasicPunishFoldState basicPunishFoldState, SmartImageView smartImageView) {
        super(0);
        this.$t = smartImageView;
        this.l2 = basicMediaCellUI;
        this.l0 = basicMediaCellUI2;
        this.l1 = basicPunishFoldState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(OpenShootTogetherCardDetailDialog openShootTogetherCardDetailDialog, Message message, C0MLN c0mln, int i) {
        super(0);
        this.$t = i;
        this.l2 = openShootTogetherCardDetailDialog;
        this.l0 = message;
        this.l1 = c0mln;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(AtomicInteger atomicInteger, AtomicInteger atomicInteger2, Function1<? super List<Bitmap>, Unit> function1, ArrayList<Bitmap> arrayList) {
        super(0);
        this.$t = arrayList;
        this.l2 = atomicInteger;
        this.l1 = atomicInteger2;
        this.l0 = function1;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        DefaultIMAlbumIterator defaultIMAlbumIterator = new DefaultIMAlbumIterator((InterfaceC567620M7x) aLambdaS287S0300000_13.l0, (InterfaceC567820M8r) aLambdaS287S0300000_13.l1, ((C567870M8w) aLambdaS287S0300000_13.l2).LJIILLIIL);
        C0M9A c0m9a = ((C567870M8w) aLambdaS287S0300000_13.l2).LJIILJJIL;
        if (c0m9a != null) {
            defaultIMAlbumIterator.e = c0m9a;
        }
        return defaultIMAlbumIterator;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        ((OpenShootTogetherCardDetailDialog) aLambdaS287S0300000_13.l2).remindFriendToParticipate((Message) aLambdaS287S0300000_13.l0, (C0MLN) aLambdaS287S0300000_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        if (((AtomicInteger) aLambdaS287S0300000_13.l2).decrementAndGet() <= 0) {
            ((Function1) aLambdaS287S0300000_13.l1).invoke((ArrayList) aLambdaS287S0300000_13.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        int eventType = ((AccessibilityEvent) aLambdaS287S0300000_13.l0).getEventType();
        if (eventType != 1 && eventType != 4) {
            if (eventType == 65536) {
                ((Config2AccessibilityDelegateGenerateProcessor.AccessibilityDelegateComposite) aLambdaS287S0300000_13.l2).getClass();
            }
        } else {
            ((AccessibilityEvent) aLambdaS287S0300000_13.l0).setChecked(true);
            ((Config2AccessibilityDelegateGenerateProcessor.AccessibilityDelegateComposite) aLambdaS287S0300000_13.l2).getClass();
            final View view = (View) aLambdaS287S0300000_13.l1;
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0LwI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        view.sendAccessibilityEvent(32768);
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        DefaultMaterialRepositoryFactory defaultMaterialRepositoryFactory = (DefaultMaterialRepositoryFactory) aLambdaS287S0300000_13.l2;
        Function1<? super Boolean, Integer> maxCursorSizeProvider = defaultMaterialRepositoryFactory.LIZJ;
        Function0 contextProvider = (Function0) aLambdaS287S0300000_13.l0;
        Function1 materialRangeProvider = (Function1) aLambdaS287S0300000_13.l1;
        Intrinsics.checkNotNullParameter(maxCursorSizeProvider, "maxCursorSizeProvider");
        Intrinsics.checkNotNullParameter(contextProvider, "contextProvider");
        Intrinsics.checkNotNullParameter(materialRangeProvider, "materialRangeProvider");
        DefaultMediaCursorProvider defaultMediaCursorProvider = new DefaultMediaCursorProvider(new DefaultMaterialRepositoryReleaser(defaultMaterialRepositoryFactory.LIZ), maxCursorSizeProvider, contextProvider, materialRangeProvider);
        C0M9A c0m9a = defaultMaterialRepositoryFactory.LJIILJJIL;
        if (c0m9a != null) {
            defaultMediaCursorProvider.g = c0m9a;
        }
        return defaultMediaCursorProvider;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        if (Intrinsics.areEqual(((C0MXN) aLambdaS287S0300000_13.l2).Z2().getUuid(), ((C577040MdP) aLambdaS287S0300000_13.l0).LIZ.getUuid())) {
            ((SmartImageView) aLambdaS287S0300000_13.l1).setImageURI("");
        } else {
            IMLog.LIZJ("currentMessage has changed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        ImageView imageView = (ImageView) aLambdaS287S0300000_13.l2;
        if (imageView != null) {
            imageView.setImageBitmap((Bitmap) aLambdaS287S0300000_13.l1);
        }
        View viewFindViewById = ((AbstractActivityC763900Tr7) aLambdaS287S0300000_13.l0).findViewById(R.id.awd);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((C2FeedArchViewModel) ((C2ComposerImpl) aLambdaS287S0300000_13.l2).h.getValue()).M70((InterfaceC534800KrT) aLambdaS287S0300000_13.l0, (IDispatcher.EventType) aLambdaS287S0300000_13.l1);
        C2FeedMonitor c2FeedMonitor = ((C2ComposerImpl) aLambdaS287S0300000_13.l2).o;
        if (c2FeedMonitor != null) {
            c2FeedMonitor.onDispatchEvent((InterfaceC534800KrT) aLambdaS287S0300000_13.l0, (IDispatcher.EventType) aLambdaS287S0300000_13.l1, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch_event, sticky: ");
        sb.append((IDispatcher.EventType) aLambdaS287S0300000_13.l2);
        sb.append(", action: ");
        sb.append((InterfaceC534800KrT) aLambdaS287S0300000_13.l0);
        sb.append(", costTime:");
        sb.append((Long) aLambdaS287S0300000_13.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        FrameLayout frameLayout = (FrameLayout) aLambdaS287S0300000_13.l0;
        Intrinsics.checkNotNull(frameLayout);
        return new PreviewView(frameLayout, (ECommerceIMMediaChooseActivity) aLambdaS287S0300000_13.l2, (C0MAG) ((Lazy) aLambdaS287S0300000_13.l1).getValue(), AFLambdaS410S0000000_50.get$arr$(64));
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        String uuid;
        Message message = ((BasicMediaCellUI) aLambdaS287S0300000_13.l2).getMessage();
        String uuid2 = null;
        if (message != null) {
            uuid = message.getUuid();
        } else {
            uuid = null;
        }
        Message message2 = ((BasicPunishFoldState) aLambdaS287S0300000_13.l0).getMessage();
        if (message2 != null) {
            uuid2 = message2.getUuid();
        }
        if (Intrinsics.areEqual(uuid, uuid2)) {
            ((SmartImageView) aLambdaS287S0300000_13.l1).setImageURI("");
        } else {
            IMLog.LIZJ("currentMessage has changed");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        HashSet hashSet = new HashSet();
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZIZ(UserRequestParam.Scene.NET);
        c0ff8.LIZ.LJ = "RelationLabelProcessor-process2";
        List<String> listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull((Iterable) ((Ref.ObjectRef) aLambdaS287S0300000_13.l1).element);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZLLL = listFilterNotNull;
        List<IMUser> listLJIJ = IMUserRepository.LJIJ(userRequestParam);
        C560910LsU c560910LsU = (C560910LsU) aLambdaS287S0300000_13.l2;
        HashMap map = (HashMap) aLambdaS287S0300000_13.l0;
        for (IMUser iMUser : listLJIJ) {
            c560910LsU.getClass();
            String strLIZLLL = C560910LsU.LIZLLL(iMUser);
            Conversation conversation = (Conversation) map.get(iMUser.getSecUid());
            if (conversation != null) {
                c560910LsU.LIZ(conversation, strLIZLLL);
                hashSet.add(conversation);
            }
        }
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        ArrayList<Conversation> arrayList = new ArrayList<>();
        arrayList.addAll(hashSet);
        c20433414qfLIZ.LIZIZ("fetchUserListWithSecUidSync", arrayList);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        Activity activity = (Activity) aLambdaS287S0300000_13.l0;
        View view = (View) aLambdaS287S0300000_13.l2;
        Intrinsics.checkNotNull(view);
        final Function0 function0 = (Function0) aLambdaS287S0300000_13.l1;
        ALog.i("ToastUtils", "showToast, use PopupToast");
        final PopupToast popupToast = new PopupToast(activity, view);
        int length_short = popupToast.getLENGTH_SHORT();
        popupToast.showToast(0, 0, 17, length_short);
        if (function0 != null) {
            Task.delay(length_short + 500).continueWith(new Continuation() { // from class: X.02gZ
                @Override // bolts.Continuation
                public final Object then(Task task) {
                    function0.invoke();
                    return Unit.INSTANCE;
                }
            }, Task.UI_THREAD_EXECUTOR);
        }
        if (activity instanceof LifecycleOwner) {
            ((LifecycleOwner) activity).getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0LY0
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("popupToast dismiss due to activity destroy, ");
                    sb.append(popupToast);
                    ALog.i("ToastUtils", StringBuilderCache.release(sb));
                    popupToast.hidePopupToast();
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        View view;
        NextLiveData<C0MFC> nextLiveData;
        C2ItemViewHolder c2ItemViewHolder = (C2ItemViewHolder) aLambdaS287S0300000_13.l1;
        if (c2ItemViewHolder != null && (view = c2ItemViewHolder.itemView) != null) {
            ResumePlayComponent resumePlayComponent = (ResumePlayComponent) aLambdaS287S0300000_13.l2;
            Aweme aweme = (Aweme) aLambdaS287S0300000_13.l0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cw__res_0x7f0a1738);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            int[] iArrLIZ = C569160MDv.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            C569170MDw c569170MDw = (C569170MDw) resumePlayComponent.e.getValue();
            if (c569170MDw != null && (nextLiveData = c569170MDw.a) != null) {
                nextLiveData.setValue(new C0MFC(aweme.getAid(), iArrLIZ));
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get view info: ");
            sb.append(C569160MDv.LIZIZ(iArrLIZ));
            StringBuilderCache.release(sb);
            return 0;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        int iCoerceAtLeast;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i = ((C550240LbH) aLambdaS287S0300000_13.l2).LIZ.getViewModel().l;
        if (i > 0 && (iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast((((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + ((DmtEditText) aLambdaS287S0300000_13.l0).getWidth()) + ViewExtKt.LIZ((DmtEditText) aLambdaS287S0300000_13.l0)) - i) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0)) != ViewExtKt.LIZ((DmtEditText) aLambdaS287S0300000_13.l0)) {
            ViewGroup.LayoutParams layoutParams = ((DmtEditText) aLambdaS287S0300000_13.l0).getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(iCoerceAtLeast);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((DmtEditText) aLambdaS287S0300000_13.l0, marginLayoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        View view = ((ShareDairyButtonBottomView) aLambdaS287S0300000_13.l2).s;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((DmtEditText) aLambdaS287S0300000_13.l0, iArr2);
        int width = ((iArr2[0] + ((DmtEditText) aLambdaS287S0300000_13.l0).getWidth()) - iArr[0]) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((ShareDairyButtonBottomView) aLambdaS287S0300000_13.l2).i.getViewModel().l = iArr[0];
        if (width > 0) {
            int width2 = ((DmtEditText) aLambdaS287S0300000_13.l0).getWidth() - ((int) ((DmtEditText) aLambdaS287S0300000_13.l0).getPaint().measureText("善语结善缘xxxxx"));
            if (width > width2) {
                width = width2;
            }
            ViewGroup.LayoutParams layoutParams = ((DmtEditText) aLambdaS287S0300000_13.l0).getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(width);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((DmtEditText) aLambdaS287S0300000_13.l0, marginLayoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS287S0300000_13 aLambdaS287S0300000_13) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(((ShareToDiaryBottomView) aLambdaS287S0300000_13.l2).LJIILJJIL(), iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen((DmtEditText) aLambdaS287S0300000_13.l0, iArr2);
        int width = ((iArr2[0] + ((DmtEditText) aLambdaS287S0300000_13.l0).getWidth()) - iArr[0]) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        ((ShareToDiaryBottomView) aLambdaS287S0300000_13.l2).i.getViewModel().l = iArr[0];
        if (width > 0) {
            int width2 = ((DmtEditText) aLambdaS287S0300000_13.l0).getWidth() - ((int) ((DmtEditText) aLambdaS287S0300000_13.l0).getPaint().measureText("善语结善缘xxx"));
            if (width > width2) {
                width = width2;
            }
            ViewGroup.LayoutParams layoutParams = ((DmtEditText) aLambdaS287S0300000_13.l0).getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMarginEnd(width);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((DmtEditText) aLambdaS287S0300000_13.l0, marginLayoutParams);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<List<String>> objectRef2, C560910LsU c560910LsU, HashMap<String, Conversation> map) {
        super(0);
        this.$t = map;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = c560910LsU;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(View view, C550240LbH c550240LbH, DmtEditText dmtEditText, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = c550240LbH;
        this.l0 = dmtEditText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(View view, ShareToDiaryBottomView shareToDiaryBottomView, DmtEditText dmtEditText, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = shareToDiaryBottomView;
        this.l0 = dmtEditText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(View view, ShareDairyButtonBottomView shareDairyButtonBottomView, DmtEditText dmtEditText, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l2 = shareDairyButtonBottomView;
        this.l0 = dmtEditText;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(C2ItemViewHolder c2ItemViewHolder, ResumePlayComponent resumePlayComponent, Aweme aweme, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2ItemViewHolder;
        this.l2 = resumePlayComponent;
        this.l0 = aweme;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(Activity activity, Activity activity2, View view, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = activity;
        this.l2 = activity2;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS287S0300000_13(AccessibilityEvent accessibilityEvent, Config2AccessibilityDelegateGenerateProcessor.AccessibilityDelegateComposite accessibilityDelegateComposite, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = accessibilityEvent;
        this.l2 = accessibilityDelegateComposite;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS287S0300000_13(FrameLayout frameLayout, FrameLayout frameLayout2, ECommerceIMMediaChooseActivity eCommerceIMMediaChooseActivity, Lazy<? extends C0MAG<InterfaceC568000M9j>> lazy) {
        super(0);
        this.$t = lazy;
        this.l0 = frameLayout;
        this.l2 = frameLayout2;
        this.l1 = eCommerceIMMediaChooseActivity;
    }
}
