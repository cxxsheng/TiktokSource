package com.bytedance.android.livesdkapi.room.handler.enterroom;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class EnterKey {
    public final String LIZ;

    public final String getName() {
        return this.LIZ;
    }

    public static class PreviewToolbar extends EnterKey {

        public static final class Gift extends PreviewToolbar {
            public static final Gift INSTANCE = new Gift();

            public Gift() {
                super("gift");
            }
        }

        public static final class Revenue extends PreviewToolbar {
            public static final Revenue INSTANCE = new Revenue();

            public Revenue() {
                super("revenue");
            }
        }

        public static final class ShoppingCart extends PreviewToolbar {
            public static final ShoppingCart INSTANCE = new ShoppingCart();

            public ShoppingCart() {
                super("shopping_cart");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PreviewToolbar(String name) {
            super(name);
            Intrinsics.checkNotNullParameter(name, "name");
        }
    }

    /* loaded from: classes16.dex */
    public static final class PreviewComment extends EnterKey {
        public static final PreviewComment INSTANCE = new PreviewComment();

        public PreviewComment() {
            super("preview_comment");
        }
    }

    public static final class PreviewLifeIcon extends EnterKey {
        public static final PreviewLifeIcon INSTANCE = new PreviewLifeIcon();

        public PreviewLifeIcon() {
            super("preview_life_icon");
        }
    }

    public EnterKey(String str) {
        this.LIZ = str;
    }
}
