package com.ss.android.ugc.aweme.album.model;

import com.bytedance.jedi.arch.State;

/* loaded from: classes9.dex */
public abstract class PermissionState implements State {

    public static final class Denied extends PermissionState {
        public static final Denied INSTANCE = new Denied();
    }

    public static final class Granted extends PermissionState {
        public static final Granted INSTANCE = new Granted();
    }

    public static final class NotAvailable extends PermissionState {
        public static final NotAvailable INSTANCE = new NotAvailable();
    }
}
