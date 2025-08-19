package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainpagefragment;

import X.AbstractC441620HDh;
import X.C039G;
import X.C0O4K;
import X.C19WS;
import X.C19WV;
import X.C21330118Sq;
import X.C21626919dg;
import X.C21629519e6;
import X.C2208591BPi;
import X.C468630IJe;
import X.C468640IJf;
import X.C468660IJh;
import X.C788130Up6;
import X.InterfaceC468650IJg;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.ScrollLogScene;
import com.ss.android.ugc.aweme.ability.UploadReason;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorConfigExp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeScrollMonitorOptExp;
import com.ss.android.ugc.aweme.homepage.monitor.CachedLinkedList;
import com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager;
import com.ss.android.ugc.aweme.monitor.scroll.IHomeScrollMonitorHandler;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes40.dex */
public final class MPFScrollMonitorComponent extends BaseComponent<ViewModel> implements C19WV {

    /* renamed from: m, reason: collision with root package name */
    public static final int f10399m;
    public static final /* synthetic */ Collection n;
    public final CoroutineScope a = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 386));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 387));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(631));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(629));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(630));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 388));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 389));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(567));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 119));
    public long k;
    public boolean l;

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return n;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFScrollMonitorComponent";
    }

    static {
        ArrayList arrayList = new ArrayList(5);
        n = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onViewDestroy"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(105, 0, State.ON_STOP, false, "onStop"));
        C21330118Sq c21330118Sq = HomeScrollMonitorConfigExp.LIZ;
        f10399m = HomeScrollMonitorConfigExp.LIZJ;
    }

    @Override // X.C19WV
    public final boolean tG() {
        String strCurrentShowTab;
        Aweme aweme;
        IHomeTabAbilityCommon iHomeTabAbilityCommon;
        String strCurrentShowTab2;
        MainScrollableViewPager mainScrollableViewPager;
        int size;
        if (HomeScrollMonitorConfigExp.LJ == 2) {
            return true;
        }
        ITopTabAbility iTopTabAbility = (ITopTabAbility) this.d.getValue();
        if (iTopTabAbility != null && (strCurrentShowTab = iTopTabAbility.currentShowTab(true)) != null && (aweme = ((C21626919dg) this.c.getValue()).i) != null && (iHomeTabAbilityCommon = (IHomeTabAbilityCommon) this.e.getValue()) != null && (strCurrentShowTab2 = iHomeTabAbilityCommon.currentShowTab()) != null && (mainScrollableViewPager = (MainScrollableViewPager) this.h.getValue()) != null && mainScrollableViewPager.LJJLIIIIJ()) {
            if (C21629519e6.LJJJJI(aweme)) {
                int i = aweme.photosCurPos;
                List<ImageUrlStruct> list = aweme.images;
                if (list != null) {
                    size = list.size();
                } else {
                    size = 0;
                }
                if (i != size - 1) {
                    return false;
                }
            }
            if ((Intrinsics.areEqual(strCurrentShowTab2, "homepage_home") && Intrinsics.areEqual(strCurrentShowTab, "homepage_hot")) || Intrinsics.areEqual(strCurrentShowTab2, "homepage_familiar")) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C19WV
    public final void Fb0(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        eJ(msg, ScrollLogScene.OTHER);
    }

    @Override // X.C19WV
    public final void cg0(boolean z) {
        C19WS c19ws = (C19WS) this.b.getValue();
        c19ws.LJFF = 0;
        c19ws.LJI = null;
        if (z && (HomeScrollMonitorOptExp.LIZ() & 4) != 0) {
            ((LinkedList) this.g.getValue()).clear();
        }
    }

    @Override // X.C19WV
    public final void Lj(UploadReason reason) {
        IHomeTabAbilityCommon iHomeTabAbilityCommon;
        String strCurrentShowTab;
        ITopTabAbility iTopTabAbility;
        String strCurrentShowTab2;
        MainScrollableViewPager mainScrollableViewPager;
        String strCurrentShowTab3;
        String strCurrentShowTab4;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C21330118Sq c21330118Sq = HomeScrollMonitorConfigExp.LIZ;
        int i = HomeScrollMonitorConfigExp.LJ;
        boolean zLJJLIIIIJ = false;
        if (i != 1) {
            if (i == 2) {
                List<String> list = HomeScrollMonitorConfigExp.LJFF;
                if (list != null && list.contains(reason.getValue())) {
                    return;
                }
            } else {
                return;
            }
        } else {
            if (reason.isStrict()) {
                return;
            }
            List<String> list2 = HomeScrollMonitorConfigExp.LJFF;
            if (list2 != null && list2.contains(reason.getValue())) {
                return;
            }
        }
        if ((reason == UploadReason.SCREEN_SHOT || reason == UploadReason.SCREEN_RECORD) && (iHomeTabAbilityCommon = (IHomeTabAbilityCommon) this.e.getValue()) != null && (strCurrentShowTab = iHomeTabAbilityCommon.currentShowTab()) != null && (iTopTabAbility = (ITopTabAbility) this.d.getValue()) != null && (strCurrentShowTab2 = iTopTabAbility.currentShowTab(true)) != null && (mainScrollableViewPager = (MainScrollableViewPager) this.h.getValue()) != null) {
            if (!mainScrollableViewPager.LJJLIIIIJ()) {
                return;
            }
            if ((!Intrinsics.areEqual(strCurrentShowTab, "homepage_home") || !Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot")) && !Intrinsics.areEqual(strCurrentShowTab, "homepage_familiar")) {
                return;
            }
        }
        if (((AbstractCollection) this.g.getValue()).isEmpty() && (reason == UploadReason.SCREEN_RECORD || reason == UploadReason.SCREEN_SHOT)) {
            return;
        }
        List listCloneAndClear = ((CachedLinkedList) this.g.getValue()).cloneAndClear();
        Aweme aweme = ((C21626919dg) this.c.getValue()).i;
        ITopTabAbility iTopTabAbility2 = (ITopTabAbility) this.d.getValue();
        String str = "null";
        if (iTopTabAbility2 == null || (strCurrentShowTab3 = iTopTabAbility2.currentShowTab(true)) == null) {
            strCurrentShowTab3 = "null";
        }
        IHomeTabAbilityCommon iHomeTabAbilityCommon2 = (IHomeTabAbilityCommon) this.e.getValue();
        if (iHomeTabAbilityCommon2 != null && (strCurrentShowTab4 = iHomeTabAbilityCommon2.currentShowTab()) != null) {
            str = strCurrentShowTab4;
        }
        MainScrollableViewPager mainScrollableViewPager2 = (MainScrollableViewPager) this.h.getValue();
        if (mainScrollableViewPager2 != null) {
            zLJJLIIIIJ = mainScrollableViewPager2.LJJLIIIIJ();
        }
        BuildersKt__Builders_commonKt.launch$default(this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new MPFScrollMonitorComponent$uploadInternal$1(aweme, zLJJLIIIIJ, str, strCurrentShowTab3, this, System.currentTimeMillis(), listCloneAndClear, reason, null), 2, null);
    }

    @Override // X.C19WV
    public final void eJ(String msg, ScrollLogScene scene) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.l = true;
        ((CachedLinkedList) this.g.getValue()).offer(msg);
        Iterator it = ((List) this.i.getValue()).iterator();
        while (it.hasNext()) {
            ((IHomeScrollMonitorHandler) it.next()).LIZIZ(msg, scene);
        }
    }

    @Override // X.C19WV
    public void onMonitorTouchEvent(MotionEvent motionEvent, boolean z) {
        if (motionEvent == null) {
            return;
        }
        if (z) {
            ((C19WS) this.b.getValue()).onMonitorTouchEvent(motionEvent);
        } else {
            C19WS c19ws = (C19WS) this.b.getValue();
            c19ws.LJFF = 0;
            c19ws.LJI = null;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action != 1 && action != 3) || !this.l) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("downTime: ");
            sb.append(this.k);
            Fb0(StringBuilderCache.release(sb));
            return;
        }
        this.k = System.currentTimeMillis();
        this.l = false;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [X.0HDh, X.0IJe] */
    /* JADX WARN: Type inference failed for: r3v4, types: [X.0HDh, X.0IJf] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        Context context;
        Object objCreateFailure;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C19WV.class, this, activity);
            return;
        }
        Object objCreateFailure2 = null;
        boolean z2 = false;
        if (i == 102) {
            C468660IJh c468660IJh = (C468660IJh) this.j.getValue();
            c468660IJh.getClass();
            if (PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy() && c468660IJh.LIZ.compareAndSet(false, true)) {
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                if (Build.VERSION.SDK_INT > 28) {
                    z2 = true;
                }
                try {
                    ContentResolver contentResolver = applicationContext.getContentResolver();
                    Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                    final CopyOnWriteArrayList<InterfaceC468650IJg> copyOnWriteArrayList = c468660IJh.LIZLLL;
                    ?? r3 = new AbstractC441620HDh(copyOnWriteArrayList) { // from class: X.0IJe
                        public final List<InterfaceC468650IJg> LIZJ;
                        public final Uri LIZLLL;
                        public AsyncContext _async_context;

                        @Override // X.AbstractC441620HDh
                        public final Uri LIZLLL() {
                            return this.LIZLLL;
                        }

                        @Override // X.AbstractC441620HDh
                        public final void LJ() {
                            Iterator<T> it = this.LIZJ.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC468650IJg) it.next()).LIZ();
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null);
                            Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "listeners");
                            this.LIZJ = copyOnWriteArrayList;
                            Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
                            this.LIZLLL = EXTERNAL_CONTENT_URI;
                        }

                        @Override // X.AbstractC441620HDh
                        public final boolean LIZ(String str) {
                            if (str == null) {
                                return false;
                            }
                            String[] strArr = AbstractC441620HDh.LIZIZ;
                            int length = strArr.length;
                            int i2 = 0;
                            while (true) {
                                if (i2 < length) {
                                    if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) strArr[i2], true)) {
                                        break;
                                    }
                                    i2++;
                                } else if (!DeviceUtils.isHuawei() || !StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) "/dcim/camera/", true) || !StringsKt__StringsJVMKt.endsWith(str, "tmp.png", true)) {
                                    return false;
                                }
                            }
                            return true;
                        }
                    };
                    c468660IJh.LIZIZ = r3;
                    C468660IJh.LIZ(contentResolver, uri, z2, r3);
                    ContentResolver contentResolver2 = applicationContext.getContentResolver();
                    Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                    final CopyOnWriteArrayList<InterfaceC468650IJg> copyOnWriteArrayList2 = c468660IJh.LIZLLL;
                    ?? r32 = new AbstractC441620HDh(copyOnWriteArrayList2) { // from class: X.0IJf
                        public final List<InterfaceC468650IJg> LIZJ;
                        public final Uri LIZLLL;
                        public AsyncContext _async_context;

                        @Override // X.AbstractC441620HDh
                        public final Uri LIZLLL() {
                            return this.LIZLLL;
                        }

                        @Override // X.AbstractC441620HDh
                        public final void LJ() {
                            Iterator<T> it = this.LIZJ.iterator();
                            while (it.hasNext()) {
                                ((InterfaceC468650IJg) it.next()).LIZIZ();
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null);
                            Intrinsics.checkNotNullParameter(copyOnWriteArrayList2, "listeners");
                            this.LIZJ = copyOnWriteArrayList2;
                            Uri EXTERNAL_CONTENT_URI = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                            Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
                            this.LIZLLL = EXTERNAL_CONTENT_URI;
                        }

                        @Override // X.AbstractC441620HDh
                        public final boolean LIZ(String str) {
                            if (str == null) {
                                return false;
                            }
                            for (String str2 : AbstractC441620HDh.LIZIZ) {
                                if (StringsKt__StringsKt.contains((CharSequence) str, (CharSequence) str2, true)) {
                                    return true;
                                }
                            }
                            return false;
                        }
                    };
                    c468660IJh.LIZJ = r32;
                    C468660IJh.LIZ(contentResolver2, uri2, z2, r32);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.scr28", "reg", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C2208591BPi.LIZIZ.LIZIZ("PageSwitch", "ScreenCaptureUtil: register failed", thM1869exceptionOrNullimpl);
                }
            }
            this.b.getValue();
            BuildersKt__Builders_commonKt.launch$default(this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new MPFScrollMonitorComponent$onViewCreated$1(this, null), 2, null);
            for (IHomeScrollMonitorHandler iHomeScrollMonitorHandler : (List) this.i.getValue()) {
                Fragment fragment = getFragment();
                if (fragment != null) {
                    context = fragment.getContext();
                } else {
                    context = null;
                }
                iHomeScrollMonitorHandler.LIZJ(context);
            }
            return;
        }
        if (i == 103) {
            C468660IJh c468660IJh2 = (C468660IJh) this.j.getValue();
            if (c468660IJh2.LIZ.compareAndSet(true, false)) {
                try {
                    ContentResolver contentResolver3 = AppContextManager.INSTANCE.getApplicationContext().getContentResolver();
                    if (contentResolver3 != null) {
                        C468630IJe c468630IJe = c468660IJh2.LIZIZ;
                        if (c468630IJe != null) {
                            C468660IJh.LIZIZ(contentResolver3, c468630IJe);
                        }
                        C468640IJf c468640IJf = c468660IJh2.LIZJ;
                        if (c468640IJf != null) {
                            C468660IJh.LIZIZ(contentResolver3, c468640IJf);
                            objCreateFailure2 = Unit.INSTANCE;
                        }
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.scr28", "unr1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure2);
                if (thM1869exceptionOrNullimpl2 != null) {
                    C2208591BPi.LIZIZ.LIZIZ("PageSwitch", "ScreenCaptureUtil: unregister failed", thM1869exceptionOrNullimpl2);
                }
                c468660IJh2.LIZLLL.clear();
                return;
            }
            return;
        }
        if (i == 104) {
            C788130Up6 c788130Up62 = C788130Up6.LIZ;
            FragmentActivity activity2 = getActivity();
            c788130Up62.getClass();
            C788130Up6.LJIIIZ(C19WV.class, this, activity2);
            Iterator it = ((List) this.i.getValue()).iterator();
            while (it.hasNext()) {
                ((IHomeScrollMonitorHandler) it.next()).onDestroy();
            }
            return;
        }
        if (i == 105) {
            C19WS c19ws = (C19WS) this.b.getValue();
            c19ws.LJFF = 0;
            c19ws.LJI = null;
        }
    }
}
