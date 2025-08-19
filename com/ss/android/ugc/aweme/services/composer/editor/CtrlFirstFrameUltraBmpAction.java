package com.ss.android.ugc.aweme.services.composer.editor;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class CtrlFirstFrameUltraBmpAction {
    public final String action;
    public final String scene;

    public final String getAction() {
        return this.action;
    }

    public final String getScene() {
        return this.scene;
    }

    public static final class None extends CtrlFirstFrameUltraBmpAction {
        public static final None INSTANCE = new None();

        public None() {
            super("none", "_");
        }
    }

    public static final class Clear extends CtrlFirstFrameUltraBmpAction {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Clear(String scene) {
            super("clear", scene);
            Intrinsics.checkNotNullParameter(scene, "scene");
        }
    }

    public static final class Set extends CtrlFirstFrameUltraBmpAction {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Set(String scene) {
            super("set", scene);
            Intrinsics.checkNotNullParameter(scene, "scene");
        }
    }

    public CtrlFirstFrameUltraBmpAction(String str, String str2) {
        this.action = str;
        this.scene = str2;
    }
}
