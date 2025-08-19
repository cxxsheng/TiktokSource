package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import X.C428090Gjk;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class PublishTaskError extends Error {
    public final String name;

    public static final class MaterialsCheckError extends PublishTaskError {
        public final C428090Gjk materialInfo;

        public final C428090Gjk getMaterialInfo() {
            return this.materialInfo;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MaterialsCheckError(C428090Gjk materialInfo) {
            super("MaterialsCheckError");
            Intrinsics.checkNotNullParameter(materialInfo, "materialInfo");
            this.materialInfo = materialInfo;
        }
    }

    public final String getName() {
        return this.name;
    }

    public static final class ActivityFinishError extends PublishTaskError {
        public static final ActivityFinishError INSTANCE = new ActivityFinishError();

        public ActivityFinishError() {
            super("ActivityFinishError");
        }
    }

    public static final class BindPhoneError extends PublishTaskError {
        public static final BindPhoneError INSTANCE = new BindPhoneError();

        public BindPhoneError() {
            super("BindPhoneError");
        }
    }

    public static final class CoverProducingError extends PublishTaskError {
        public static final CoverProducingError INSTANCE = new CoverProducingError();

        public CoverProducingError() {
            super("CoverProducingError");
        }
    }

    public static final class EmptyPublishCoverError extends PublishTaskError {
        public static final EmptyPublishCoverError INSTANCE = new EmptyPublishCoverError();

        public EmptyPublishCoverError() {
            super("NoPublishCoverError");
        }
    }

    public static final class EmptyPublishTitleAndCoverError extends PublishTaskError {
        public static final EmptyPublishTitleAndCoverError INSTANCE = new EmptyPublishTitleAndCoverError();

        public EmptyPublishTitleAndCoverError() {
            super("NoPublishTitleAndCoverError");
        }
    }

    public static final class EmptyPublishTitleError extends PublishTaskError {
        public static final EmptyPublishTitleError INSTANCE = new EmptyPublishTitleError();

        public EmptyPublishTitleError() {
            super("NoPublishTitleError");
        }
    }

    public static final class HashTagCountError extends PublishTaskError {
        public static final HashTagCountError INSTANCE = new HashTagCountError();

        public HashTagCountError() {
            super("HashTagCountError");
        }
    }

    public static final class MaterialsCheckingError extends PublishTaskError {
        public static final MaterialsCheckingError INSTANCE = new MaterialsCheckingError();

        public MaterialsCheckingError() {
            super("MaterialsCheckingError");
        }
    }

    public static final class NetworkUnavailableError extends PublishTaskError {
        public static final NetworkUnavailableError INSTANCE = new NetworkUnavailableError();

        public NetworkUnavailableError() {
            super("NetworkUnavailableError");
        }
    }

    public static final class NoLoginError extends PublishTaskError {
        public static final NoLoginError INSTANCE = new NoLoginError();

        public NoLoginError() {
            super("NoLoginError");
        }
    }

    public static final class NoNetworkError extends PublishTaskError {
        public static final NoNetworkError INSTANCE = new NoNetworkError();

        public NoNetworkError() {
            super("NoNetworkError");
        }
    }

    public static final class PaymentVideoMusicCheckError extends PublishTaskError {
        public static final PaymentVideoMusicCheckError INSTANCE = new PaymentVideoMusicCheckError();

        public PaymentVideoMusicCheckError() {
            super("PaymentVideoMusicCheckError");
        }
    }

    public static final class PublishTimeError extends PublishTaskError {
        public static final PublishTimeError INSTANCE = new PublishTimeError();

        public PublishTimeError() {
            super("PublishTimeError");
        }
    }

    public static final class SaveDraftError extends PublishTaskError {
        public static final SaveDraftError INSTANCE = new SaveDraftError();

        public SaveDraftError() {
            super("SaveDraftError");
        }
    }

    public static final class ScheduledPublishFriendsDailyError extends PublishTaskError {
        public static final ScheduledPublishFriendsDailyError INSTANCE = new ScheduledPublishFriendsDailyError();

        public ScheduledPublishFriendsDailyError() {
            super("ScheduledPublishFriendsDailyError");
        }
    }

    public static final class ServicePrePostCheckError extends PublishTaskError {
        public static final ServicePrePostCheckError INSTANCE = new ServicePrePostCheckError();

        public ServicePrePostCheckError() {
            super("ServicePrePostCheckError");
        }
    }

    public static final class ShouldShowRedPacketPoiNoticeError extends PublishTaskError {
        public static final ShouldShowRedPacketPoiNoticeError INSTANCE = new ShouldShowRedPacketPoiNoticeError();

        public ShouldShowRedPacketPoiNoticeError() {
            super("ShouldShowRedPacketPoiNoticeError");
        }
    }

    public static final class ShouldShowSyncWaringError extends PublishTaskError {
        public static final ShouldShowSyncWaringError INSTANCE = new ShouldShowSyncWaringError();

        public ShouldShowSyncWaringError() {
            super("ShouldShowSyncWaringError");
        }
    }

    public static final class TeenModeForbidError extends PublishTaskError {
        public static final TeenModeForbidError INSTANCE = new TeenModeForbidError();

        public TeenModeForbidError() {
            super("TeenModeForbidError");
        }
    }

    public PublishTaskError(String str) {
        this.name = str;
    }
}
