package com.ss.android.ugc.aweme.account.service;

/* loaded from: classes13.dex */
public interface IBindService {

    public static class BindEvent {
        public boolean isSuccessful;

        public BindEvent() {
        }

        public BindEvent(boolean z) {
            this.isSuccessful = z;
        }
    }

    public static class ModifyMobileEvent {
        public boolean isSuccessful;

        public ModifyMobileEvent() {
        }

        public ModifyMobileEvent(boolean z) {
            this.isSuccessful = z;
        }
    }
}
