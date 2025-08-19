package kotlin.jvm.internal;

import X.C0MEN;
import X.C1445005eP;
import X.C1724660us9;
import X.C1743650vMm;
import X.C1749700vWX;
import X.C197347123a;
import X.C470940ISb;
import X.C551560LdP;
import X.C554370Lhw;
import X.InterfaceC551120Lch;
import X.InterfaceC580460Miv;
import Y.ACListenerS26S0200000_13;
import Y.ACallableS110S0200000_13;
import android.app.Activity;
import android.content.Context;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.SurfaceSlidesAnimModelProvider;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.SaveMediaEntrance;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.ImMediaPreHandleManager;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.view.DmtStatusViewDialog;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.profile.tab.adapter.mixlist.MediaMixListViewHolder;
import com.ss.android.ugc.aweme.profile.viewmodel.MediaMixListState;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty1;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ALambdaS91S0400000_13 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0400000_13(MediaChooseViewModel2 mediaChooseViewModel2, MediaChooseViewModel2 mediaChooseViewModel22, MediaModel mediaModel, Context context, Function1<? super Integer, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l3 = mediaChooseViewModel2;
        this.l2 = mediaChooseViewModel22;
        this.l1 = mediaModel;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0400000_13(Function3 function3, KProperty1 kProperty1, KProperty1 kProperty12, KProperty1 kProperty13, int i) {
        super(1);
        this.$t = i;
        this.l0 = function3;
        this.l1 = kProperty1;
        this.l2 = kProperty12;
        this.l3 = kProperty13;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        final String str = (String) obj;
        final DmtStatusViewDialog dmtStatusViewDialog = (DmtStatusViewDialog) aLambdaS91S0400000_13.l1;
        final Activity activity = (Activity) aLambdaS91S0400000_13.l0;
        final ImEditOutData imEditOutData = (ImEditOutData) aLambdaS91S0400000_13.l2;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS91S0400000_13.l3;
        C470940ISb.LIZIZ(new Runnable() { // from class: X.0M8N
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Pair pair;
                dmtStatusViewDialog.dismiss();
                String str2 = str;
                if (str2 != null && str2.length() != 0) {
                    pair = new Pair(Boolean.TRUE, 0);
                } else {
                    pair = new Pair(Boolean.FALSE, -2);
                }
                boolean zBooleanValue = ((Boolean) pair.getFirst()).booleanValue();
                int iIntValue = ((Number) pair.getSecond()).intValue();
                if (zBooleanValue) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("download path = ");
                    sb.append(str);
                    IMLog.i("mango/share", StringBuilderCache.release(sb));
                    final Activity activity2 = activity;
                    final String str3 = str;
                    final ImEditOutData imEditOutData2 = imEditOutData;
                    final Ref.ObjectRef<SaveMediaEntrance> objectRef2 = objectRef;
                    C0M7K c0m7k = new C0M7K() { // from class: X.0M8P
                        @Override // X.C0M7K
                        public final String getMimeType() {
                            return null;
                        }

                        @Override // X.C0M7K
                        public final String getPath() {
                            return str3;
                        }

                        @Override // X.C0M7K
                        public final Boolean isVideo() {
                            return Boolean.valueOf(Intrinsics.areEqual(imEditOutData2.getMediaType(), "im_video"));
                        }

                        @Override // X.C0M7K
                        public final void LIZ(Boolean bool) {
                            boolean zBooleanValue2 = bool.booleanValue();
                            C1728520uyN c1728520uyN = C1728520uyN.LIZ;
                            boolean zBooleanValue3 = isVideo().booleanValue();
                            Activity activity3 = activity2;
                            c1728520uyN.getClass();
                            C470940ISb.LIZIZ(new C0M1T(activity3, zBooleanValue2, zBooleanValue3));
                            if (zBooleanValue2) {
                                SaveMediaEntrance saveMediaEntrance = objectRef2.element;
                                if (saveMediaEntrance != null) {
                                    saveMediaEntrance.setEntranceStatus(SaveMediaEntrance.Status.Success);
                                    return;
                                }
                                return;
                            }
                            SaveMediaEntrance saveMediaEntrance2 = objectRef2.element;
                            if (saveMediaEntrance2 == null) {
                                return;
                            }
                            saveMediaEntrance2.setEntranceStatus(SaveMediaEntrance.Status.Failed);
                        }
                    };
                    Intrinsics.checkNotNullParameter(activity2, "activity");
                    ImTask.callInBackground("IMEditMediaHelper_saveEditMediaToAlbum", new ACallableS110S0200000_13(activity2, c0m7k, 7));
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("download failed because errorCode = ");
                sb2.append(iIntValue);
                IMLog.i("mango/share", StringBuilderCache.release(sb2));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        Throwable th = (Throwable) obj;
        C1445005eP c1445005eP = (C1445005eP) ((Ref.ObjectRef) aLambdaS91S0400000_13.l0).element;
        if (c1445005eP != null) {
            c1445005eP.LIZ.hidePopupToast();
        }
        PopupToast popupToast = (PopupToast) ((Ref.ObjectRef) aLambdaS91S0400000_13.l2).element;
        if (popupToast != null) {
            popupToast.dismiss();
        }
        ToastUtil.centerToast("生成失败,请重试");
        ((ObservableEmitter) aLambdaS91S0400000_13.l3).onError(th);
        ((CompositeDisposable) aLambdaS91S0400000_13.l1).clear();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        Throwable th = (Throwable) obj;
        if (((AtomicBoolean) aLambdaS91S0400000_13.l2).compareAndSet(false, true)) {
            Intrinsics.checkNotNull(th);
            C197347123a.LIZIZ("CGCoreMonitor", "get xplay param error", th);
            ((Function1) aLambdaS91S0400000_13.l0).invoke((JSONObject) aLambdaS91S0400000_13.l3);
            Disposable disposable = (Disposable) ((Ref.ObjectRef) aLambdaS91S0400000_13.l1).element;
            if (disposable != null) {
                disposable.dispose();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        C551560LdP transitionInfo = (C551560LdP) obj;
        Intrinsics.checkNotNullParameter(transitionInfo, "$this$transitionInfo");
        View view = (View) aLambdaS91S0400000_13.l1;
        transitionInfo.LIZ = view;
        transitionInfo.LIZIZ = (Aweme) aLambdaS91S0400000_13.l3;
        transitionInfo.LIZLLL = new SurfaceSlidesAnimModelProvider((FragmentActivity) aLambdaS91S0400000_13.l2, view, (SurfaceView) aLambdaS91S0400000_13.l0, 20);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        IMUser iMUser = (IMUser) obj;
        InterfaceC580460Miv interfaceC580460Miv = (InterfaceC580460Miv) aLambdaS91S0400000_13.l3;
        Intrinsics.checkNotNull(iMUser);
        C1743650vMm c1743650vMmLIZJ = interfaceC580460Miv.LIZJ(iMUser.getUid());
        c1743650vMmLIZJ.LJIIJ((EmojiContent) aLambdaS91S0400000_13.l0);
        c1743650vMmLIZJ.LJI((C1724660us9) aLambdaS91S0400000_13.l2);
        c1743650vMmLIZJ.LJFF((C1749700vWX) aLambdaS91S0400000_13.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        MediaMixListState state = (MediaMixListState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        TextView textView = (TextView) aLambdaS91S0400000_13.l2;
        if (textView != null) {
            textView.setText(((SeriesStructV2) aLambdaS91S0400000_13.l1).seriesName);
        }
        View view = (View) aLambdaS91S0400000_13.l0;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS26S0200000_13((MediaMixListViewHolder) aLambdaS91S0400000_13.l3, (SeriesStructV2) aLambdaS91S0400000_13.l1, 80));
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object invoke$9(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        return ((Function3) aLambdaS91S0400000_13.l0).invoke(((KProperty1) aLambdaS91S0400000_13.l1).get(obj), ((KProperty1) aLambdaS91S0400000_13.l2).get(obj), ((KProperty1) aLambdaS91S0400000_13.l3).get(obj));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        if (((Boolean) obj).booleanValue()) {
            if (!((Ref.BooleanRef) aLambdaS91S0400000_13.l0).element && ((Ref.BooleanRef) aLambdaS91S0400000_13.l1).element && (doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) ((Lazy) aLambdaS91S0400000_13.l3).getValue()) != null && doubleBallSwipeRefreshLayout.isRefreshing()) {
                DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = (DoubleBallSwipeRefreshLayout) ((Lazy) aLambdaS91S0400000_13.l3).getValue();
                if (doubleBallSwipeRefreshLayout2 != null) {
                    doubleBallSwipeRefreshLayout2.setRefreshing(false);
                }
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    bottomTabAbility.p40("HOME", false);
                }
                ViewGroup viewGroup = (ViewGroup) ((Lazy) aLambdaS91S0400000_13.l2).getValue();
                if (viewGroup != null) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.clearAnimation();
                    }
                    ViewExtensionsKt.makeGone(viewGroup);
                }
            }
            ((Ref.BooleanRef) aLambdaS91S0400000_13.l0).element = true;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        C554370Lhw c554370Lhw;
        Collection collection;
        List list;
        List list2 = (List) obj;
        C0MEN c0men = (C0MEN) aLambdaS91S0400000_13.l3;
        if (c0men != null) {
            c0men.e = false;
        }
        if (((Ref.BooleanRef) aLambdaS91S0400000_13.l2).element && list2 != null && !list2.isEmpty() && ((Ref.BooleanRef) aLambdaS91S0400000_13.l1).element && (c554370Lhw = (C554370Lhw) ((C2FeedAbsFlow) aLambdaS91S0400000_13.l0).ol1().getValue()) != null && (collection = c554370Lhw.LIZIZ) != null && (list = CollectionsKt___CollectionsKt.toList(collection)) != null && !list.isEmpty()) {
            C0MEN c0men2 = (C0MEN) aLambdaS91S0400000_13.l3;
            if (c0men2 != null) {
                c0men2.e = true;
            }
            list2.addAll(0, list);
        }
        ((Ref.BooleanRef) aLambdaS91S0400000_13.l2).element = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS91S0400000_13 aLambdaS91S0400000_13, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            final MediaChooseViewModel2 mediaChooseViewModel2 = (MediaChooseViewModel2) aLambdaS91S0400000_13.l3;
            final MediaModel mediaModel = (MediaModel) aLambdaS91S0400000_13.l2;
            final Context context = (Context) aLambdaS91S0400000_13.l1;
            final Function1 function1 = (Function1) aLambdaS91S0400000_13.l0;
            mediaChooseViewModel2.getClass();
            C470940ISb.LIZIZ(new Runnable() { // from class: X.0Ls5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (mediaChooseViewModel2.nl1(mediaModel, context, function1)) {
                        List<MediaModel> value = mediaChooseViewModel2.ul1().getValue();
                        if (value == null) {
                            value = new ArrayList<>();
                        }
                        if (value.size() < mediaChooseViewModel2.ql1()) {
                            if (!value.contains(mediaModel)) {
                                value.add(mediaModel);
                            }
                            mediaChooseViewModel2.f10536t.remove(mediaModel);
                            mediaChooseViewModel2.ul1().setValue(value);
                            function1.invoke(Integer.valueOf(value.indexOf(mediaModel) + 1));
                            IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("selectMedia select ");
                            sb.append(mediaModel.getRelativePath());
                            sb.append(' ');
                            sb.append(mediaModel.getFilePath());
                            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        } else {
                            function1.invoke(-1);
                        }
                    }
                    ImMediaPreHandleManager.LIZIZ(mediaModel, mediaChooseViewModel2.h);
                }
            });
        } else {
            DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
            Context context2 = (Context) aLambdaS91S0400000_13.l1;
            DuxToastV2.makeShowSystemToast$default(duxToastV2, context2, context2.getString(R.string.__res_0x7f113cff), null, null, 0, false, null, false, 252, null);
            ((Function1) aLambdaS91S0400000_13.l0).invoke(-1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0400000_13(AtomicBoolean atomicBoolean, AtomicBoolean atomicBoolean2, Function1<? super JSONObject, Unit> function1, JSONObject jSONObject, Ref.ObjectRef<Disposable> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l2 = atomicBoolean;
        this.l0 = atomicBoolean2;
        this.l3 = function1;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0400000_13(C0MEN c0men, C0MEN c0men2, Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, C2FeedAbsFlow<? extends InterfaceC551120Lch, ? extends Object, ? extends FlowAwemeSet> c2FeedAbsFlow) {
        super(1);
        this.$t = c2FeedAbsFlow;
        this.l3 = c0men;
        this.l2 = c0men2;
        this.l1 = booleanRef;
        this.l0 = booleanRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0400000_13(View view, Aweme aweme, FragmentActivity fragmentActivity, SurfaceView surfaceView, int i) {
        super(1);
        this.$t = i;
        this.l1 = view;
        this.l3 = aweme;
        this.l2 = fragmentActivity;
        this.l0 = surfaceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0400000_13(InterfaceC580460Miv interfaceC580460Miv, EmojiContent emojiContent, C1724660us9 c1724660us9, C1749700vWX c1749700vWX, int i) {
        super(1);
        this.$t = i;
        this.l3 = interfaceC580460Miv;
        this.l0 = emojiContent;
        this.l2 = c1724660us9;
        this.l1 = c1749700vWX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0400000_13(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Ref.BooleanRef booleanRef3, Lazy<? extends DoubleBallSwipeRefreshLayout> lazy, Lazy<? extends ViewGroup> lazy2) {
        super(1);
        this.$t = lazy2;
        this.l0 = booleanRef;
        this.l1 = booleanRef2;
        this.l3 = booleanRef3;
        this.l2 = lazy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0400000_13(DmtStatusViewDialog dmtStatusViewDialog, DmtStatusViewDialog dmtStatusViewDialog2, Activity activity, ImEditOutData imEditOutData, Ref.ObjectRef<SaveMediaEntrance> objectRef) {
        super(1);
        this.$t = objectRef;
        this.l1 = dmtStatusViewDialog;
        this.l0 = dmtStatusViewDialog2;
        this.l2 = activity;
        this.l3 = imEditOutData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS91S0400000_13(Ref.ObjectRef objectRef, Ref.ObjectRef<C1445005eP> objectRef2, Ref.ObjectRef<PopupToast> objectRef3, ObservableEmitter<Pair<Integer, String>> observableEmitter, CompositeDisposable compositeDisposable) {
        super(1);
        this.$t = compositeDisposable;
        this.l0 = objectRef;
        this.l2 = objectRef2;
        this.l3 = objectRef3;
        this.l1 = observableEmitter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS91S0400000_13(TextView textView, SeriesStructV2 seriesStructV2, View view, MediaMixListViewHolder mediaMixListViewHolder, int i) {
        super(1);
        this.$t = i;
        this.l2 = textView;
        this.l1 = seriesStructV2;
        this.l0 = view;
        this.l3 = mediaMixListViewHolder;
    }
}
