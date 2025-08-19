package com.tt.miniapp.cast;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class SimpleOnConnStatusChanged implements IOnCastConnectionStatusChanged {
    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onCastInfoUpdate(CastInfo castInfo) {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onCastProgressChanged(long j, long j2) {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onCompletion() {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onConnectionStateChanged(int i) {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onLoading() {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
        Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onPause() {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onPlayStateChanged(boolean z) {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onSeekComplete(long j, long j2) {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onStart() {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onStop() {
    }

    @Override // com.tt.miniapp.cast.IOnCastConnectionStatusChanged
    public void onVolumeChanged(float f) {
    }
}
