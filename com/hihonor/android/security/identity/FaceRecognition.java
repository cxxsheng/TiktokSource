package com.hihonor.android.security.identity;

import android.content.Context;
import android.os.CancellationSignal;
import java.util.Optional;

/* loaded from: classes49.dex */
public class FaceRecognition {

    public static abstract class AuthenticationCallback {
        public void onAuthenticationFailed() {
            throw new RuntimeException("Stub!");
        }

        public void onAuthenticationSucceeded() {
            throw new RuntimeException("Stub!");
        }

        public AuthenticationCallback() {
            throw new RuntimeException("Stub!");
        }

        public void onAuthenticationError(int i, CharSequence charSequence) {
            throw new RuntimeException("Stub!");
        }

        public void onAuthenticationHelp(int i, CharSequence charSequence) {
            throw new RuntimeException("Stub!");
        }
    }

    public static final class FaceRecognitionCapability {
        public boolean is3D() {
            throw new RuntimeException("Stub!");
        }

        public boolean isSupported() {
            throw new RuntimeException("Stub!");
        }

        public FaceRecognitionCapability() {
            throw new RuntimeException("Stub!");
        }
    }

    public Optional<FaceRecognitionCapability> getFaceRecognitionCapability() {
        throw new RuntimeException("Stub!");
    }

    public boolean hasEnrolledTemplates() {
        throw new RuntimeException("Stub!");
    }

    public FaceRecognition() {
        throw new RuntimeException("Stub!");
    }

    public static FaceRecognition getFaceRecognition(Context context) {
        throw new RuntimeException("Stub!");
    }

    public void authenticate(CancellationSignal cancellationSignal, AuthenticationCallback authenticationCallback) {
        throw new RuntimeException("Stub!");
    }
}
