package com.ss.android.ugc.aweme.music.v2;

import X.AbstractC1336630kmI;
import X.C1075160dyZ;
import X.C1173804bl;
import X.C1332420kfV;
import X.C1336660kmL;
import X.C1336710kmQ;
import X.C1336800kmZ;
import X.C1336910kmk;
import X.C1337100kn3;
import X.C1337570kno;
import X.C2234501CQz;
import X.C2263631Dc6;
import X.C432510Gqs;
import X.C544300LGf;
import X.C752490TWy;
import X.InterfaceC1335140kjt;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.model.MusicInterestData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentDataProxy;
import com.ss.android.ugc.aweme.music.pagedata.TrackParams;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.ui.MusicDetailActivity;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailFeedDataPresenter;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailFeedListPresenter;
import com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailTitlePresenter;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailFeedViewModel;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicInterestViewModel;
import com.ss.android.ugc.aweme.music.v2.widgets.MusicDetailRecyclerView;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailCollectBubbleDismissEvent;
import com.ss.android.ugc.aweme.music.viewmodel.MusicDetailPlayerVM;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.shortvideo.MagicReportData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS153S1100000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScope;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class MusicDetailFragment extends Fragment implements Disposable, SceneInterface {
    public static final /* synthetic */ int w = 0;
    public MusicDetailFragmentData d;
    public MagicReportData e;
    public DmtStatusView h;
    public MusicDetailRecyclerView j;
    public C1337100kn3 k;
    public MusicDetailViewModel l;

    /* renamed from: m, reason: collision with root package name */
    public MusicDetailFeedViewModel f11411m;
    public C1336660kmL n;
    public MusicInterestViewModel o;
    public MusicDetailTitlePresenter p;
    public C1336910kmk q;
    public MusicDetailBottomController r;

    /* renamed from: t, reason: collision with root package name */
    public MusicDetailFeedListPresenter f11412t;
    public MusicDetailFeedDataPresenter u;
    public final /* synthetic */ C1075160dyZ c = new C1075160dyZ();
    public long f = -1;
    public boolean g = true;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(423));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 445));

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.c.dispose();
    }

    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/music/v2/MusicDetailFragment";
    }

    public String getSceneSimpleName() {
        return "MusicDetailFragment";
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.c.isDisposed();
    }

    public final String vV() {
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        return musicDetailFragmentData.getMusicId();
    }

    public final MusicDetailTitlePresenter xV() {
        MusicDetailTitlePresenter musicDetailTitlePresenter = this.p;
        if (musicDetailTitlePresenter != null) {
            return musicDetailTitlePresenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTitlePresenter");
        return null;
    }

    public ViewModelProvider zV() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return new ViewModelProvider(fragmentActivityRequireActivity);
    }

    public final void BV() {
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        MusicDetailFragmentData musicDetailFragmentData2 = null;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        if (musicDetailFragmentData.getChooseMusicRequest() != null) {
            return;
        }
        MusicInterestViewModel musicInterestViewModel = (MusicInterestViewModel) zV().get(MusicInterestViewModel.class);
        MusicDetailFragmentData musicDetailFragmentData3 = this.d;
        if (musicDetailFragmentData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
        } else {
            musicDetailFragmentData2 = musicDetailFragmentData3;
        }
        musicInterestViewModel.d = musicDetailFragmentData2;
        musicInterestViewModel.cl1();
        this.o = musicInterestViewModel;
    }

    public LifecycleOwner getLifecycleOwner() {
        C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[MusicDetailFragmentV2.kt#getLifecycleOwner], tools detail, mStatusView, requireActivity()=");
        sb.append(requireActivity());
        ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        return fragmentActivityRequireActivity;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C1336910kmk c1336910kmk = this.q;
        if (c1336910kmk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectionVM");
            c1336910kmk = null;
        }
        c1336910kmk.bl1(MusicDetailCollectBubbleDismissEvent.Pause);
        if (this.f != -1) {
            MobClickHelper.onEvent(getContext(), "stay_time", "single_song", String.valueOf(System.currentTimeMillis() - this.f), vV());
            this.f = -1L;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        this.f = System.currentTimeMillis();
        if (this.g && NetworkUtils.isNetworkAvailable(requireContext())) {
            AV();
            BV();
        }
        this.g = false;
    }

    public final String wV() {
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        if (!TextUtils.isEmpty(musicDetailFragmentData.getStickerIds())) {
            MusicDetailFragmentData musicDetailFragmentData2 = this.d;
            if (musicDetailFragmentData2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData2 = null;
            }
            ArrayList arrayListLIZ = C1336800kmZ.LIZ(musicDetailFragmentData2.getStickerIds());
            if (!arrayListLIZ.isEmpty()) {
                return (String) arrayListLIZ.get(0);
            }
        }
        return null;
    }

    public final void AV() {
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        MusicDetailFeedViewModel musicDetailFeedViewModel = null;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        MusicDetailListMonitor musicDetailListMonitor = new MusicDetailListMonitor(fragmentActivityRequireActivity, musicDetailFragmentData, zV());
        String strVV = vV();
        if (strVV == null) {
            strVV = "";
        }
        ((MusicDetailFeedViewModel) musicDetailListMonitor.LIZLLL.getValue()).d.observe(musicDetailListMonitor.LIZ, new C1173804bl(new ALambdaS153S1100000_28(musicDetailListMonitor, strVV, 9)));
        ((MusicDetailFeedViewModel) musicDetailListMonitor.LIZLLL.getValue()).c.observe(musicDetailListMonitor.LIZ, new C1173804bl(new ALambdaS153S1100000_28(musicDetailListMonitor, strVV, 10)));
        MusicDetailFeedViewModel musicDetailFeedViewModel2 = this.f11411m;
        if (musicDetailFeedViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("musicDetailFeedViewModel");
        } else {
            musicDetailFeedViewModel = musicDetailFeedViewModel2;
        }
        musicDetailFeedViewModel.Zk1(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        AbstractC1336630kmI abstractC1336630kmI = (AbstractC1336630kmI) this.v.getValue();
        Activity activity = abstractC1336630kmI.a;
        if (activity instanceof MusicDetailActivity) {
            ((MusicDetailActivity) activity).unRegisterActivityOnKeyDownListener(abstractC1336630kmI);
        }
        EventBusWrapper.unregister(this);
        MusicInterestViewModel musicInterestViewModel = this.o;
        if (musicInterestViewModel != null) {
            musicInterestViewModel.b.setValue(new MusicInterestData(null, null, null, null));
            musicInterestViewModel.c.setValue(C1336710kmQ.LIZ);
            musicInterestViewModel.f.dispose();
        }
        MusicDetailFeedListPresenter musicDetailFeedListPresenter = this.f11412t;
        if (musicDetailFeedListPresenter != null) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Observer<BreakPointUpdate> observer = musicDetailFeedListPresenter.LJFF;
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LJIJ(observer);
        }
    }

    public final boolean uV() {
        Music music;
        MusicDetailFragmentData musicDetailFragmentData = this.d;
        String musicName = null;
        if (musicDetailFragmentData == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData = null;
        }
        if (musicDetailFragmentData.isMultiDetail()) {
            return false;
        }
        MusicDetailFragmentData musicDetailFragmentData2 = this.d;
        if (musicDetailFragmentData2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData2 = null;
        }
        if (musicDetailFragmentData2.getCandidateMusic() != null) {
            return true;
        }
        MusicDetailFragmentData musicDetailFragmentData3 = this.d;
        if (musicDetailFragmentData3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageData");
            musicDetailFragmentData3 = null;
        }
        Aweme aweme = musicDetailFragmentData3.getAweme();
        if (aweme != null && (music = aweme.getMusic()) != null) {
            musicName = music.getMusicName();
        }
        return !TextUtils.isEmpty(musicName);
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.music.v2.MusicDetailFragment$onViewCreated$4", f = "MusicDetailFragment.kt", i = {}, l = {331, 332}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.music.v2.MusicDetailFragment$onViewCreated$4, reason: invalid class name */
    public static final class AnonymousClass4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass4(Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return MusicDetailFragment.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.music.v2.MusicDetailFragment$onViewCreated$4$1", f = "MusicDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.music.v2.MusicDetailFragment$onViewCreated$4$1, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            public /* synthetic */ boolean Z$0;
            public int label;

            public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(continuation);
                anonymousClass1.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.Z$0);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        @DebugMetadata(c = "com.ss.android.ugc.aweme.music.v2.MusicDetailFragment$onViewCreated$4$2", f = "MusicDetailFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.ss.android.ugc.aweme.music.v2.MusicDetailFragment$onViewCreated$4$2, reason: invalid class name */
        /* loaded from: classes45.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Boolean>, Object> {
            public /* synthetic */ boolean Z$0;
            public int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.Z$0 = ((Boolean) obj).booleanValue();
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Boolean> continuation) {
                return invoke(bool.booleanValue(), continuation);
            }

            public final Object invoke(boolean z, Continuation<? super Boolean> continuation) {
                return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return Boxing.boxBoolean(this.Z$0);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:103:0x01e9  */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:20:0x004c  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x0102 A[LOOP:0: B:40:0x00fc->B:42:0x0102, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:43:0x0110  */
        /* JADX WARN: Removed duplicated region for block: B:60:0x0153  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r15) {
            /*
                Method dump skipped, instructions count: 499
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.MusicDetailFragment.AnonymousClass4.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C1336910kmk c1336910kmk = this.q;
        if (c1336910kmk == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mCollectionVM");
            c1336910kmk = null;
        }
        c1336910kmk.bl1(MusicDetailCollectBubbleDismissEvent.Scroll);
    }

    @Subscribe
    public final void onAntiCrawlerEvent(C2263631Dc6 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        if (str != null) {
            MusicDetailFragmentData musicDetailFragmentData = null;
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/v1/music/detail/?", false, 2, (Object) null)) {
                EventBusWrapper.cancelEventDelivery(event);
                DmtStatusView dmtStatusView = this.h;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mStatusView");
                    dmtStatusView = null;
                }
                if (dmtStatusView.showOnRefresh(false)) {
                    MusicDetailViewModel musicDetailViewModel = this.l;
                    if (musicDetailViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("musicDetailViewModel");
                        musicDetailViewModel = null;
                    }
                    MusicDetailFragmentData musicDetailFragmentData2 = this.d;
                    if (musicDetailFragmentData2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("pageData");
                    } else {
                        musicDetailFragmentData = musicDetailFragmentData2;
                    }
                    musicDetailViewModel.cl1(musicDetailFragmentData);
                    AV();
                    BV();
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        if (getActivity() instanceof ViewModelStoreOwner) {
            ViewModelProvider viewModelProviderZV = zV();
            viewModelProviderZV.get(MusicDetailPlayerVM.class);
            this.l = (MusicDetailViewModel) viewModelProviderZV.get(MusicDetailViewModel.class);
            this.f11411m = (MusicDetailFeedViewModel) viewModelProviderZV.get(MusicDetailFeedViewModel.class);
            this.n = (C1336660kmL) viewModelProviderZV.get(C1336660kmL.class);
            this.q = (C1336910kmk) viewModelProviderZV.get(C1336910kmk.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:235:0x06bd  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0731  */
    /* JADX WARN: Type inference failed for: r0v48, types: [X.0km9] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r24, android.os.Bundle r25) {
        /*
            Method dump skipped, instructions count: 1858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.MusicDetailFragment.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        boolean z;
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (i == 0 && i2 == -1 && intent != null && (stringExtra = intent.getStringExtra("MUSIC_TITLE")) != null) {
            MusicDetailViewModel musicDetailViewModel = this.l;
            MDMusic mDMusic = null;
            if (musicDetailViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("musicDetailViewModel");
                musicDetailViewModel = null;
            }
            musicDetailViewModel.getClass();
            MusicDetail value = musicDetailViewModel.f.getValue();
            if (value != null) {
                MDMusic mDMusicLJJLIIIJLJLI = value.LJJLIIIJLJLI();
                if (mDMusicLJJLIIIJLJLI != null) {
                    mDMusicLJJLIIIJLJLI.setMusicName(stringExtra);
                    String extra = mDMusicLJJLIIIJLJLI.getExtra();
                    if (extra != null && extra.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        mDMusicLJJLIIIJLJLI.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject().put("has_edited", 1)));
                    } else {
                        mDMusicLJJLIIIJLJLI.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(mDMusicLJJLIIIJLJLI.getExtra()).put("has_edited", 1)));
                    }
                    mDMusic = mDMusicLJJLIIIJLJLI;
                }
                value.LJJLJLI(mDMusic);
                musicDetailViewModel.f.setValue(value);
                C432510Gqs c432510Gqs = C432510Gqs.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[MusicDetailViewModel.kt musicTitleChange] tools detail, music crash, _data.value=");
                sb.append(musicDetailViewModel.f.getValue());
                ToolsLogUtil.d(c432510Gqs, StringBuilderCache.release(sb));
            }
        }
        SceneContextTracker.pop(zPush);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        ToolsLogUtil.d(C432510Gqs.LIZIZ, "[MusicDetailFragmentV2.kt onCreateView] tools detail, music crash");
        Bundle arguments = getArguments();
        if (arguments != null) {
            MusicDetailFragmentDataProxy.Companion.getClass();
            MusicDetailFragmentData musicDetailFragmentDataLIZIZ = C1337570kno.LIZIZ(arguments);
            this.d = musicDetailFragmentDataLIZIZ;
            TrackParams trackingParams = musicDetailFragmentDataLIZIZ.getTrackingParams();
            if (trackingParams != null) {
                C544300LGf.LIZLLL(trackingParams.getOriginBundle());
            }
            MusicDetailFragmentData musicDetailFragmentData = this.d;
            MusicDetailFragmentData musicDetailFragmentData2 = null;
            if (musicDetailFragmentData == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData = null;
            }
            musicDetailFragmentData.setHalfScreen(Boolean.FALSE);
            MusicDetailFragmentData musicDetailFragmentData3 = this.d;
            if (musicDetailFragmentData3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData3 = null;
            }
            this.e = C752490TWy.LIZ(musicDetailFragmentData3.getEnterRouteUri());
            C1336910kmk c1336910kmk = this.q;
            if (c1336910kmk == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mCollectionVM");
                c1336910kmk = null;
            }
            MusicDetailFragmentData musicDetailFragmentData4 = this.d;
            if (musicDetailFragmentData4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData4 = null;
            }
            c1336910kmk.c = musicDetailFragmentData4;
            MusicDetailFragmentData musicDetailFragmentData5 = this.d;
            if (musicDetailFragmentData5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData5 = null;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                numValueOf = Integer.valueOf(activity.hashCode());
            } else {
                numValueOf = null;
            }
            musicDetailFragmentData5.setActivityId(numValueOf);
            MusicDetailFragmentData musicDetailFragmentData6 = this.d;
            if (musicDetailFragmentData6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("pageData");
                musicDetailFragmentData6 = null;
            }
            InterfaceC1335140kjt interfaceC1335140kjtLIZIZ = C1332420kfV.LIZIZ(musicDetailFragmentData6.getActivityId());
            if (interfaceC1335140kjtLIZIZ != null) {
                MusicDetailFragmentData musicDetailFragmentData7 = this.d;
                if (musicDetailFragmentData7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageData");
                    musicDetailFragmentData7 = null;
                }
                interfaceC1335140kjtLIZIZ.setAwemeId(musicDetailFragmentData7.getAwemeId());
                MusicDetailFragmentData musicDetailFragmentData8 = this.d;
                if (musicDetailFragmentData8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pageData");
                } else {
                    musicDetailFragmentData2 = musicDetailFragmentData8;
                }
                interfaceC1335140kjtLIZIZ.setEnterFrom(musicDetailFragmentData2.getFrom());
            }
        }
        return C2234501CQz.LIZIZ(getContext(), R.layout.__res_0x7f0d2642, viewGroup, false, -1);
    }
}
