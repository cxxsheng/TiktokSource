package com.bytedance.livesdk.preview.event;

/* loaded from: classes16.dex */
public abstract class VHEvent {
    public /* synthetic */ VHEvent(int i) {
        this();
    }

    public static final class OnViewHolderSelect extends VHEvent {
        public static final OnViewHolderSelect LIZ = new OnViewHolderSelect();

        public OnViewHolderSelect() {
            super(0);
        }
    }

    public static final class OnViewHolderUnSelect extends VHEvent {
        public static final OnViewHolderUnSelect LIZ = new OnViewHolderUnSelect();

        public OnViewHolderUnSelect() {
            super(0);
        }
    }

    public VHEvent() {
    }
}
