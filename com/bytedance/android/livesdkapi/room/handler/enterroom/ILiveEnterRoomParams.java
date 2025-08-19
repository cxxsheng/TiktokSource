package com.bytedance.android.livesdkapi.room.handler.enterroom;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.room.handler.enterroom.EnterKey;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public interface ILiveEnterRoomParams {
    public static final Companion Companion = Companion.LIZ;

    Bundle getBusinessBundle();

    String getClickMethod();

    Map<String, String> getCommonLogParams();

    EnterKey getEnterKey();

    Bundle getFirstRoomLogParams();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ;
        public static final ILiveEnterRoomParams LIZIZ;

        static {
            Companion companion = new Companion();
            LIZ = companion;
            LIZIZ = companion.simple(new EnterKey() { // from class: X.0s4r
            }, "");
        }

        @JvmStatic
        public final ILiveEnterRoomParams simple(final EnterKey enterKey, final String clickMethod) {
            Intrinsics.checkNotNullParameter(enterKey, "enterKey");
            Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
            return new ILiveEnterRoomParams(enterKey, clickMethod) { // from class: X.0r2d
                public final EnterKey LIZ;
                public final String LIZIZ;
                public final Bundle LIZJ = new Bundle();
                public final Map<String, String> LIZLLL = MapsKt__MapsKt.emptyMap();

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final Bundle getFirstRoomLogParams() {
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final Bundle getBusinessBundle() {
                    return this.LIZJ;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final String getClickMethod() {
                    return this.LIZIZ;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final Map<String, String> getCommonLogParams() {
                    return this.LIZLLL;
                }

                @Override // com.bytedance.android.livesdkapi.room.handler.enterroom.ILiveEnterRoomParams
                public final EnterKey getEnterKey() {
                    return this.LIZ;
                }

                {
                    this.LIZ = enterKey;
                    this.LIZIZ = clickMethod;
                }
            };
        }
    }
}
