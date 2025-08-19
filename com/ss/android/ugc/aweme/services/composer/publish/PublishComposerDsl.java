package com.ss.android.ugc.aweme.services.composer.publish;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.composer.common.ChallengeDsl;
import com.ss.android.ugc.aweme.services.composer.common.DualCameraDsl;
import com.ss.android.ugc.aweme.services.composer.common.LandingStrategyDsl;
import com.ss.android.ugc.aweme.services.composer.common.PublishHotSpotDsl;
import com.ss.android.ugc.aweme.services.composer.common.PublishSettingDsl;
import com.ss.android.ugc.aweme.services.composer.common.TextDsl;
import com.ss.ugc.aweme.creation.LandingStrategy;
import com.ss.ugc.aweme.creation.base.Text;
import com.ss.ugc.aweme.creation.publish.Anchor;
import com.ss.ugc.aweme.creation.publish.Challenge;
import com.ss.ugc.aweme.creation.publish.DualCamera;
import com.ss.ugc.aweme.creation.publish.Mission;
import com.ss.ugc.aweme.creation.publish.Permission;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class PublishComposerDsl extends PublishComposerCompat {
    public static final Companion Companion = new Companion();
    public static final Lazy<List<Field>> FIELDS$delegate = LazyKt__LazyJVMKt.lazy((PublishComposerDsl$Companion$FIELDS$2) new Function0<List<? extends Field>>() { // from class: com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl$Companion$FIELDS$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends Field> invoke() throws SecurityException {
            ArrayList arrayList = new ArrayList();
            invoke$getAllFields(arrayList, PublishComposerDsl.class);
            List<? extends Field> listDistinct = CollectionsKt___CollectionsKt.distinct(arrayList);
            Iterator<T> it = listDistinct.iterator();
            while (it.hasNext()) {
                ((AccessibleObject) it.next()).setAccessible(true);
            }
            return listDistinct;
        }

        public static final void invoke$getAllFields(List<Field> list, Class<?> cls) {
            if (Intrinsics.areEqual(cls, PublishComposer.class)) {
                Field[] declaredFields = cls.getDeclaredFields();
                Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
                CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields);
                return;
            }
            Field[] declaredFields2 = cls.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields2, "getDeclaredFields(...)");
            CollectionsKt__MutableCollectionsKt.addAll(list, declaredFields2);
            Class<? super Object> superclass = cls.getSuperclass();
            if (superclass != null) {
                invoke$getAllFields(list, superclass);
            }
        }
    });

    public static final class Companion {
        public final List<Field> getFIELDS() {
            return PublishComposerDsl.FIELDS$delegate.getValue();
        }
    }

    public final Anchor anchor(Function1<? super AnchorDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AnchorDsl anchorDsl = new AnchorDsl();
        init.invoke(anchorDsl);
        setAnchor(anchorDsl);
        return anchorDsl;
    }

    public final Challenge challenge(Function1<? super ChallengeDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ChallengeDsl challengeDsl = new ChallengeDsl();
        init.invoke(challengeDsl);
        setChallenge(challengeDsl);
        return challengeDsl;
    }

    public final DualCamera dualCamera(Function1<? super DualCameraDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        DualCameraDsl dualCameraDsl = new DualCameraDsl();
        init.invoke(dualCameraDsl);
        setDualCamera(dualCameraDsl);
        return dualCameraDsl;
    }

    public final PublishHotSpotDsl hotspot(Function1<? super PublishHotSpotDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PublishHotSpotDsl publishHotSpotDsl = new PublishHotSpotDsl();
        init.invoke(publishHotSpotDsl);
        setHotspot(publishHotSpotDsl);
        return publishHotSpotDsl;
    }

    public final LandingStrategy landingStrategy(Function1<? super LandingStrategyDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        LandingStrategyDsl landingStrategyDsl = new LandingStrategyDsl();
        init.invoke(landingStrategyDsl);
        setLandingStrategy(landingStrategyDsl);
        return landingStrategyDsl;
    }

    public final Mission mission(Function1<? super MissionDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MissionDsl missionDsl = new MissionDsl();
        init.invoke(missionDsl);
        setMission(missionDsl);
        return missionDsl;
    }

    public final Permission permission(Function1<? super PermissionDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PermissionDsl permissionDsl = new PermissionDsl();
        init.invoke(permissionDsl);
        setPermission(permissionDsl);
        return permissionDsl;
    }

    public final PublishSettingDsl publishSetting(Function1<? super PublishSettingDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PublishSettingDsl publishSettingDsl = new PublishSettingDsl();
        init.invoke(publishSettingDsl);
        setSettings(publishSettingDsl);
        return publishSettingDsl;
    }

    public final Text text(Function1<? super TextDsl, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextDsl textDsl = new TextDsl();
        init.invoke(textDsl);
        setText(textDsl);
        return textDsl;
    }

    public final void copyFrom(PublishComposer publishComposer) {
        if (publishComposer == null) {
            return;
        }
        for (Field field : Companion.getFIELDS()) {
            try {
                field.set(this, field.get(publishComposer));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ser.com13.pu.PublishComposerDsl", "copyFrom", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
