package com.google.ar.core;

import com.google.ar.core.exceptions.AnchorNotSupportedForHostingException;
import com.google.ar.core.exceptions.CameraNotAvailableException;
import com.google.ar.core.exceptions.CloudAnchorsNotConfiguredException;
import com.google.ar.core.exceptions.DataInvalidFormatException;
import com.google.ar.core.exceptions.DataUnsupportedVersionException;
import com.google.ar.core.exceptions.DeadlineExceededException;
import com.google.ar.core.exceptions.FatalException;
import com.google.ar.core.exceptions.GooglePlayServicesLocationLibraryNotLinkedException;
import com.google.ar.core.exceptions.ImageInsufficientQualityException;
import com.google.ar.core.exceptions.LocationPermissionNotGrantedException;
import com.google.ar.core.exceptions.MetadataNotFoundException;
import com.google.ar.core.exceptions.MissingGlContextException;
import com.google.ar.core.exceptions.NotTrackingException;
import com.google.ar.core.exceptions.NotYetAvailableException;
import com.google.ar.core.exceptions.PlaybackFailedException;
import com.google.ar.core.exceptions.RecordingFailedException;
import com.google.ar.core.exceptions.ResourceExhaustedException;
import com.google.ar.core.exceptions.SessionNotPausedException;
import com.google.ar.core.exceptions.SessionPausedException;
import com.google.ar.core.exceptions.SessionUnsupportedException;
import com.google.ar.core.exceptions.TextureNotSetException;
import com.google.ar.core.exceptions.UnavailableApkTooOldException;
import com.google.ar.core.exceptions.UnavailableArcoreNotInstalledException;
import com.google.ar.core.exceptions.UnavailableDeviceNotCompatibleException;
import com.google.ar.core.exceptions.UnavailableSdkTooOldException;
import com.google.ar.core.exceptions.UnavailableUserDeclinedInstallationException;
import com.google.ar.core.exceptions.UnsupportedConfigurationException;

/* loaded from: classes30.dex */
public enum af {
    SUCCESS(null, 0),
    ERROR_INVALID_ARGUMENT(IllegalArgumentException.class, -1),
    ERROR_FATAL(FatalException.class, -2),
    ERROR_SESSION_PAUSED(SessionPausedException.class, -3),
    ERROR_SESSION_NOT_PAUSED(SessionNotPausedException.class, -4),
    ERROR_NOT_TRACKING(NotTrackingException.class, -5),
    ERROR_TEXTURE_NOT_SET(TextureNotSetException.class, -6),
    ERROR_MISSING_GL_CONTEXT(MissingGlContextException.class, -7),
    ERROR_UNSUPPORTED_CONFIGURATION(UnsupportedConfigurationException.class, -8),
    ERROR_LOCATION_PERMISSION_NOT_GRANTED(LocationPermissionNotGrantedException.class, -21),
    ERROR_GOOGLE_PLAY_SERVICES_LOCATION_LIBRARY_NOT_LINKED(GooglePlayServicesLocationLibraryNotLinkedException.class, -22),
    l("ERROR_CAMERA_PERMISSION_NOT_GRANTED", "Camera permission is not granted", -9),
    ERROR_DEADLINE_EXCEEDED(DeadlineExceededException.class, -10),
    ERROR_RESOURCE_EXHAUSTED(ResourceExhaustedException.class, -11),
    ERROR_NOT_YET_AVAILABLE(NotYetAvailableException.class, -12),
    ERROR_CAMERA_NOT_AVAILABLE(CameraNotAvailableException.class, -13),
    ERROR_ANCHOR_NOT_SUPPORTED_FOR_HOSTING(AnchorNotSupportedForHostingException.class, -16),
    ERROR_IMAGE_INSUFFICIENT_QUALITY(ImageInsufficientQualityException.class, -17),
    ERROR_DATA_INVALID_FORMAT(DataInvalidFormatException.class, -18),
    ERROR_DATA_UNSUPPORTED_VERSION(DataUnsupportedVersionException.class, -19),
    ERROR_ILLEGAL_STATE(IllegalStateException.class, -20),
    ERROR_RECORDING_FAILED(RecordingFailedException.class, -23),
    ERROR_PLAYBACK_FAILED(PlaybackFailedException.class, -24),
    ERROR_SESSION_UNSUPPORTED(SessionUnsupportedException.class, -25),
    ERROR_METADATA_NOT_FOUND(MetadataNotFoundException.class, -26),
    ERROR_CLOUD_ANCHORS_NOT_CONFIGURED(CloudAnchorsNotConfiguredException.class, -14),
    A("ERROR_INTERNET_PERMISSION_NOT_GRANTED", "Internet permission is not granted", -15),
    UNAVAILABLE_ARCORE_NOT_INSTALLED(UnavailableArcoreNotInstalledException.class, -100),
    UNAVAILABLE_DEVICE_NOT_COMPATIBLE(UnavailableDeviceNotCompatibleException.class, -101),
    UNAVAILABLE_APK_TOO_OLD(UnavailableApkTooOldException.class, -103),
    UNAVAILABLE_SDK_TOO_OLD(UnavailableSdkTooOldException.class, -104),
    UNAVAILABLE_USER_DECLINED_INSTALLATION(UnavailableUserDeclinedInstallationException.class, -105);

    public final int G;
    public final Class<? extends Exception> H;
    public final String I;

    af(Class cls, int i) {
        this(str, null, i);
    }

    af(String str, String str2, int i) {
        this.G = i;
        this.H = cls;
        this.I = str2;
    }
}
