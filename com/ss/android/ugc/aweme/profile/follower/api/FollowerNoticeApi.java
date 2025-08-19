package com.ss.android.ugc.aweme.profile.follower.api;

import X.C0G0B;
import X.C0G0M;
import Y.AConsumerS106S0100000_19;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FollowerNoticeApi {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene DEFAULT;
        public static final Scene FRONTIER;
        public final int VALUE;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public final int getVALUE() {
            return this.VALUE;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("DEFAULT", 0, 0);
            DEFAULT = scene;
            Scene scene2 = new Scene("FRONTIER", 1, 1);
            FRONTIER = scene2;
            Scene[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i, int i2) {
            this.VALUE = i2;
        }
    }

    @JvmStatic
    public static final void LIZ(int i, Function1<? super ProfileFollowerNoticeResponse, Unit> onSuccess, final Function1<? super Throwable, Unit> onFailure) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFailure, "onFailure");
        C0G0B.LIZ(((IFollowerNoticeApi) C0G0M.LIZIZ.create(IFollowerNoticeApi.class)).getFollowerNotice(i)).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(onSuccess, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 559), 191), new AConsumerS106S0100000_19((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.profile.follower.api.FollowerNoticeApi$getProfileFollowerNoticeAsync$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                Throwable th2 = th;
                Function1<Throwable, Unit> function1 = onFailure;
                Intrinsics.checkNotNull(th2);
                function1.invoke(th2);
                return Unit.INSTANCE;
            }
        }, 191));
    }
}
