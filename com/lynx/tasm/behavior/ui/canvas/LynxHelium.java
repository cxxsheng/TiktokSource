package com.lynx.tasm.behavior.ui.canvas;

import android.content.ContextWrapper;
import com.he.lynx.player.IHeliumPlayer;
import com.lynx.tasm.INativeLibraryLoader;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.provider.CanvasProvider;
import com.lynx.tasm.utils.LynxFrameRateControl;

/* loaded from: classes30.dex */
public class LynxHelium extends CanvasProvider implements LynxFrameRateControl.VSyncListener {
    public static LynxHelium mInstance = new LynxHelium();
    public ContextWrapper mContextWrapper;
    public ErrorHandler mErrorHandler;
    public INativeLibraryLoader mNativeSoLoader;
    public PermissionHandler mPermissionHandler;
    public IHeliumPlayer.HeliumPlayerFactory mPlayerFactory;

    public interface ErrorHandler {
        void onReceivedError(LynxError lynxError);
    }

    public interface OnPermissionListener {
        void onPermissionDenied();

        void onPermissionGranted();
    }

    public interface PermissionHandler {
        void requestPermissions(String[] strArr, OnPermissionListener onPermissionListener);

        boolean verifyHasPermission(String[] strArr);
    }

    @Override // com.lynx.tasm.utils.LynxFrameRateControl.VSyncListener
    public void OnVSync(long j) {
    }

    public void addWeakErrorHandler(ErrorHandler errorHandler) {
    }

    public String getCacheDirAbsolutePath() {
        return null;
    }

    public boolean isHeliumInitSuccess() {
        return false;
    }

    public boolean loadNativeLibrary(String str) {
        return false;
    }

    public void onPause() {
    }

    public void onResume() {
    }

    public void removeAllCanvasRefs(LynxView lynxView) {
    }

    public void removeWeakErrorHandler(ErrorHandler errorHandler) {
    }

    public void setEffectLibraryUrlFallback(String str, boolean z) {
    }

    public void setEffectResourceDownloadInfo(String str, String str2, boolean z) {
    }

    public void setSmashUrlFallback(String str, boolean z) {
    }

    public void useExternalEffectLibrary(String str, boolean z) {
    }

    public void useLocalEffectPlatformAndRender(boolean z) {
    }

    public boolean validateEffect(boolean z) {
        return false;
    }

    public static LynxHelium getInstance() {
        return mInstance;
    }

    public ContextWrapper contextWrapper() {
        return this.mContextWrapper;
    }

    public ErrorHandler errorHandler() {
        return this.mErrorHandler;
    }

    public INativeLibraryLoader libraryLoader() {
        return this.mNativeSoLoader;
    }

    public PermissionHandler permissionHandler() {
        return this.mPermissionHandler;
    }

    public void setErrorHandler(ErrorHandler errorHandler) {
        this.mErrorHandler = errorHandler;
    }

    public void setPermissionHandler(PermissionHandler permissionHandler) {
        this.mPermissionHandler = permissionHandler;
    }

    public void setPlayerFactory(IHeliumPlayer.HeliumPlayerFactory heliumPlayerFactory) {
        this.mPlayerFactory = heliumPlayerFactory;
    }

    public void init(ContextWrapper contextWrapper, INativeLibraryLoader iNativeLibraryLoader) {
        init(contextWrapper, iNativeLibraryLoader, null, null);
    }

    public void init(ContextWrapper contextWrapper, INativeLibraryLoader iNativeLibraryLoader, ErrorHandler errorHandler, PermissionHandler permissionHandler) {
        this.mNativeSoLoader = iNativeLibraryLoader;
        if (errorHandler != null) {
            this.mErrorHandler = errorHandler;
        }
        if (permissionHandler != null) {
            this.mPermissionHandler = permissionHandler;
        }
        this.mContextWrapper = contextWrapper;
    }
}
