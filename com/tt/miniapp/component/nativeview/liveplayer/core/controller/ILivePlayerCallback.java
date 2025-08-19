package com.tt.miniapp.component.nativeview.liveplayer.core.controller;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public interface ILivePlayerCallback {

    public static class SimpleCallback implements ILivePlayerCallback {
        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
        public void onCompletion() {
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
        public void onError(int i, String errMsg, String url) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            Intrinsics.checkNotNullParameter(url, "url");
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
        public void onLoading(String url) {
            Intrinsics.checkNotNullParameter(url, "url");
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
        public void onMuteChange() {
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
        public void onStart() {
        }

        @Override // com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback
        public void onStopped() {
        }
    }

    void onCompletion();

    void onError(int i, String str, String str2);

    void onLoading(String str);

    void onMuteChange();

    void onStart();

    void onStopped();
}
