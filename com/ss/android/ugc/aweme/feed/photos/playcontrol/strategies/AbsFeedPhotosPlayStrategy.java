package com.ss.android.ugc.aweme.feed.photos.playcontrol.strategies;

import X.C04T2;
import X.C1074800dxz;
import X.C1657110t7C;
import X.C1657120t7D;
import X.C1657150t7G;
import X.C1657190t7K;
import X.C1657200t7L;
import X.C1657230t7O;
import X.C1657410t7g;
import X.C1660490tCe;
import X.InterfaceC1657270t7S;
import X.InterfaceC1657320t7X;
import X.InterfaceC1657450t7k;
import X.InterfaceC1657860t8P;
import com.bytedance.android.horizon.base.IPlayController;
import com.bytedance.ies.ugc.aweme.category.utils.LogLevel;
import com.bytedance.ies.ugc.aweme.photos.vm.IFeedSlidesPhotosVM;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.api.ICommonHorizonView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes28.dex */
public abstract class AbsFeedPhotosPlayStrategy<STATE extends C04T2> implements InterfaceC1657320t7X<STATE> {
    public static final /* synthetic */ KProperty<Object>[] LJIIL;
    public boolean LIZ;
    public final C1657410t7g LIZIZ;
    public final Function0 LIZJ;
    public final Function0 LIZLLL;
    public final C1657120t7D LJ;
    public final Function0 LJFF;
    public final Function0 LJI;
    public final C1657200t7L LJII;
    public final C1657110t7C LJIIIIZZ;
    public final C1657150t7G LJIIIZ;
    public final C1657230t7O LJIIJ;
    public final C1657190t7K LJIIJJI;

    public void LJIIL() {
    }

    @Override // X.InterfaceC1657320t7X
    public final void bind() {
        this.LIZ = true;
    }

    @Override // X.InterfaceC1657320t7X
    public final void unBind() {
        this.LIZ = false;
        LJIIL();
    }

    public final Aweme LIZLLL() {
        VideoItemParams videoItemParamsLJIIIZ = LJIIIZ();
        if (videoItemParamsLJIIIZ != null) {
            return videoItemParamsLJIIIZ.getAweme();
        }
        return null;
    }

    public final ICommonHorizonView LJ() {
        C1657120t7D c1657120t7D = this.LJ;
        if (c1657120t7D != null) {
            return c1657120t7D.LIZ;
        }
        return null;
    }

    public final IFeedSlidesPhotosVM LJFF() {
        return (IFeedSlidesPhotosVM) C1074800dxz.LIZJ(this.LIZLLL, LJIIL[1]);
    }

    public final IPinchViewModel LJI() {
        return (IPinchViewModel) C1074800dxz.LIZJ(this.LJI, LJIIL[3]);
    }

    public final IPlayController LJII() {
        C1657120t7D c1657120t7D = this.LJ;
        if (c1657120t7D != null) {
            return c1657120t7D.LIZIZ;
        }
        return null;
    }

    public final InterfaceC1657860t8P LJIIIIZZ() {
        return (InterfaceC1657860t8P) C1074800dxz.LIZJ(this.LJFF, LJIIL[2]);
    }

    public final VideoItemParams LJIIIZ() {
        C1657190t7K c1657190t7K = this.LJIIJJI;
        if (c1657190t7K != null) {
            return c1657190t7K.LIZ;
        }
        return null;
    }

    public final boolean LJIIJJI() {
        C1657230t7O c1657230t7O = this.LJIIJ;
        if (c1657230t7O != null) {
            return c1657230t7O.LIZ;
        }
        return false;
    }

    public final boolean LJIIJ() {
        ICommonHorizonView iCommonHorizonViewLJ = LJ();
        if (iCommonHorizonViewLJ != null) {
            return C1660490tCe.LJFF(LIZLLL(), iCommonHorizonViewLJ.getCurrentPosition());
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(AbsFeedPhotosPlayStrategy.class, "feedItemFragmentVM", "getFeedItemFragmentVM()Lcom/ss/android/ugc/aweme/feed/quick/viewmodel/FeedItemFragmentVM;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(AbsFeedPhotosPlayStrategy.class, "feedSlidesPhotosVM", "getFeedSlidesPhotosVM()Lcom/bytedance/ies/ugc/aweme/photos/vm/IFeedSlidesPhotosVM;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(AbsFeedPhotosPlayStrategy.class, "storyFeedViewModel", "getStoryFeedViewModel()Lcom/ss/android/ugc/aweme/familiar/feed/api/viewmodel/IStoryFeedViewModel;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(AbsFeedPhotosPlayStrategy.class, "pinchVM", "getPinchVM()Lcom/ss/android/ugc/aweme/familiar/feed/api/IPinchViewModel;", 0);
        Reflection.property1(propertyReference1Impl4);
        LJIIL = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // X.InterfaceC1657320t7X
    public void LIZ(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    @Override // X.InterfaceC1657320t7X
    public void LIZIZ(STATE state) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public AbsFeedPhotosPlayStrategy(InterfaceC1657450t7k contextGetter) {
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        if (Intrinsics.areEqual(C1657410t7g.class, InterfaceC1657270t7S.class)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CHECK YOUR CODE! type: ");
            sb.append(C1657410t7g.class);
            sb.append(", object: ");
            sb.append((Object) null);
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(StringBuilderCache.release(sb));
            String message = illegalArgumentException.getMessage();
            message = message == null ? "" : message;
            LogLevel logLevel = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException, "PhotosPlayContext: ".concat(message));
        }
        this.LIZIZ = (C1657410t7g) contextGetter.get(C1657410t7g.class);
        this.LIZJ = new ALambdaS864S0100000_33(this, 333);
        this.LIZLLL = new ALambdaS864S0100000_33(this, 334);
        if (Intrinsics.areEqual(C1657120t7D.class, InterfaceC1657270t7S.class)) {
            IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("CHECK YOUR CODE! type: " + C1657120t7D.class + ", object: null");
            String message2 = illegalArgumentException2.getMessage();
            message2 = message2 == null ? "" : message2;
            LogLevel logLevel2 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException2, "PhotosPlayContext: ".concat(message2));
        }
        this.LJ = (C1657120t7D) contextGetter.get(C1657120t7D.class);
        this.LJFF = new ALambdaS864S0100000_33(this, 336);
        this.LJI = new ALambdaS864S0100000_33(this, 335);
        if (Intrinsics.areEqual(C1657200t7L.class, InterfaceC1657270t7S.class)) {
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("CHECK YOUR CODE! type: " + C1657200t7L.class + ", object: null");
            String message3 = illegalArgumentException3.getMessage();
            message3 = message3 == null ? "" : message3;
            LogLevel logLevel3 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException3, "PhotosPlayContext: ".concat(message3));
        }
        this.LJII = (C1657200t7L) contextGetter.get(C1657200t7L.class);
        if (Intrinsics.areEqual(C1657110t7C.class, InterfaceC1657270t7S.class)) {
            IllegalArgumentException illegalArgumentException4 = new IllegalArgumentException("CHECK YOUR CODE! type: " + C1657110t7C.class + ", object: null");
            String message4 = illegalArgumentException4.getMessage();
            message4 = message4 == null ? "" : message4;
            LogLevel logLevel4 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException4, "PhotosPlayContext: ".concat(message4));
        }
        this.LJIIIIZZ = (C1657110t7C) contextGetter.get(C1657110t7C.class);
        if (Intrinsics.areEqual(C1657150t7G.class, InterfaceC1657270t7S.class)) {
            IllegalArgumentException illegalArgumentException5 = new IllegalArgumentException("CHECK YOUR CODE! type: " + C1657150t7G.class + ", object: null");
            String message5 = illegalArgumentException5.getMessage();
            message5 = message5 == null ? "" : message5;
            LogLevel logLevel5 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException5, "PhotosPlayContext: ".concat(message5));
        }
        this.LJIIIZ = (C1657150t7G) contextGetter.get(C1657150t7G.class);
        if (Intrinsics.areEqual(C1657230t7O.class, InterfaceC1657270t7S.class)) {
            IllegalArgumentException illegalArgumentException6 = new IllegalArgumentException("CHECK YOUR CODE! type: " + C1657230t7O.class + ", object: null");
            String message6 = illegalArgumentException6.getMessage();
            message6 = message6 == null ? "" : message6;
            LogLevel logLevel6 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException6, "PhotosPlayContext: ".concat(message6));
        }
        this.LJIIJ = (C1657230t7O) contextGetter.get(C1657230t7O.class);
        if (Intrinsics.areEqual(C1657190t7K.class, InterfaceC1657270t7S.class)) {
            IllegalArgumentException illegalArgumentException7 = new IllegalArgumentException("CHECK YOUR CODE! type: " + C1657190t7K.class + ", object: null");
            String message7 = illegalArgumentException7.getMessage();
            String str = message7 != null ? message7 : "";
            LogLevel logLevel7 = LogLevel.VERBOSE;
            EnsureManager.ensureNotReachHere(illegalArgumentException7, "PhotosPlayContext: ".concat(str));
        }
        this.LJIIJJI = (C1657190t7K) contextGetter.get(C1657190t7K.class);
    }
}
