package com.bytedance.android.xr.ringtone.ui.select.page.viewmodel;

import X.C1824700xTV;
import X.C506170JmO;
import X.C533600KpX;
import X.C533610KpY;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.business.user.XrUserManager;
import com.bytedance.android.xr.ringtone.ui.viewmodel.XrRingToneMediatorViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.music.model.CollectedMusicList;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes5.dex */
public final class XrRingToneCollectPageViewModel extends XrRingToneBasePageViewModel {
    public final String l = "collect";

    /* renamed from: m, reason: collision with root package name */
    public final String f7408m;
    public final String n;

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final String getScene() {
        return this.l;
    }

    public XrRingToneCollectPageViewModel() {
        String strLJFF;
        String strLJI;
        C1824700xTV c1824700xTVLIZ = XrUserManager.LIZ();
        String str = "";
        this.f7408m = (c1824700xTVLIZ == null || (strLJI = c1824700xTVLIZ.LJI()) == null) ? "" : strLJI;
        C1824700xTV c1824700xTVLIZ2 = XrUserManager.LIZ();
        if (c1824700xTVLIZ2 != null && (strLJFF = c1824700xTVLIZ2.LJFF()) != null) {
            str = strLJFF;
        }
        this.n = str;
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void fetch() {
        super.fetch();
        this.d = false;
        this.e = 0;
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533610KpY(CoroutineExceptionHandler.Key, this)), null, new AnonymousClass2(null), 2, null);
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void loadMore() {
        if (!this.d) {
            return;
        }
        super.loadMore();
        BuildersKt__Builders_commonKt.launch$default(this, Dispatchers.getMain().plus(new C533600KpX(CoroutineExceptionHandler.Key, this)), null, new C2428182(null), 2, null);
    }

    @Override // com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneBasePageViewModel
    public final void Yk1(XrRingToneMediatorViewModel mediratorViewModel) {
        Intrinsics.checkNotNullParameter(mediratorViewModel, "mediratorViewModel");
        this.b = mediratorViewModel;
        this.g.addSource(mediratorViewModel.j, new C506170JmO(new ALambdaS896S0100000_12(this, 56)));
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel$fetch$2", f = "XrRingToneCollectPageViewModel.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel$fetch$2, reason: invalid class name */
    public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneCollectPageViewModel.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                } else {
                    ResultKt.throwOnFailure(obj);
                    CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                    XrRingToneCollectPageViewModel$fetch$2$response$1 xrRingToneCollectPageViewModel$fetch$2$response$1 = new XrRingToneCollectPageViewModel$fetch$2$response$1(XrRingToneCollectPageViewModel.this, null);
                    this.label = 1;
                    obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneCollectPageViewModel$fetch$2$response$1, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
                CollectedMusicList collectedMusicList = (CollectedMusicList) obj;
                XrRingToneCollectPageViewModel.this.d = collectedMusicList.isHasMore();
                List<Music> items = collectedMusicList.getItems();
                if (items == null) {
                    items = CollectionsKt__CollectionsKt.emptyList();
                }
                XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel = XrRingToneCollectPageViewModel.this;
                xrRingToneCollectPageViewModel.e += 50;
                xrRingToneCollectPageViewModel.f = false;
                xrRingToneCollectPageViewModel.Zk1(items, true);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.x.ringtone.ui.sel2.pag.vie1.XrRingToneCollectPageViewModel$fetch$2", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel2 = XrRingToneCollectPageViewModel.this;
                xrRingToneCollectPageViewModel2.e = 0;
                xrRingToneCollectPageViewModel2.f = false;
                xrRingToneCollectPageViewModel2.Zk1(CollectionsKt__CollectionsKt.emptyList(), true);
            }
            return Unit.INSTANCE;
        }
    }

    @DebugMetadata(c = "com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel$loadMore$2", f = "XrRingToneCollectPageViewModel.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.android.xr.ringtone.ui.select.page.viewmodel.XrRingToneCollectPageViewModel$loadMore$2, reason: invalid class name and case insensitive filesystem */
    public static final class C2428182 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public C2428182(Continuation<? super C2428182> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return XrRingToneCollectPageViewModel.this.new C2428182(continuation);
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
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
                XrRingToneCollectPageViewModel$loadMore$2$response$1 xrRingToneCollectPageViewModel$loadMore$2$response$1 = new XrRingToneCollectPageViewModel$loadMore$2$response$1(XrRingToneCollectPageViewModel.this, null);
                this.label = 1;
                obj = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, xrRingToneCollectPageViewModel$loadMore$2$response$1, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            CollectedMusicList collectedMusicList = (CollectedMusicList) obj;
            XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel = XrRingToneCollectPageViewModel.this;
            xrRingToneCollectPageViewModel.f = true;
            xrRingToneCollectPageViewModel.d = collectedMusicList.isHasMore();
            List<Music> items = collectedMusicList.getItems();
            if (items == null) {
                items = CollectionsKt__CollectionsKt.emptyList();
            }
            if (items.isEmpty()) {
                XrRingToneCollectPageViewModel.this.d = false;
            }
            XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel2 = XrRingToneCollectPageViewModel.this;
            xrRingToneCollectPageViewModel2.e += 50;
            List listEmptyList = (List) xrRingToneCollectPageViewModel2.h.getValue();
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            XrRingToneCollectPageViewModel xrRingToneCollectPageViewModel3 = XrRingToneCollectPageViewModel.this;
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(listEmptyList);
            arrayList.addAll(items);
            xrRingToneCollectPageViewModel3.Zk1(arrayList, false);
            return Unit.INSTANCE;
        }
    }
}
