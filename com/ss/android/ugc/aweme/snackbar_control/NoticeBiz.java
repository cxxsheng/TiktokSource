package com.ss.android.ugc.aweme.snackbar_control;

import com.bytedance.dux.popupNotice.NoticeExtra;

/* loaded from: classes40.dex */
public abstract class NoticeBiz extends NoticeExtra {
    public final String LIZ;

    public static final class CREATIVE_COMMON extends NoticeBiz {
        public static final CREATIVE_COMMON INSTANCE = new CREATIVE_COMMON();

        public CREATIVE_COMMON() {
            super("creative_common");
        }
    }

    public static final class CREATIVE_DELETE_POST extends NoticeBiz {
        public static final CREATIVE_DELETE_POST INSTANCE = new CREATIVE_DELETE_POST();

        public CREATIVE_DELETE_POST() {
            super("creative_delete_post");
        }
    }

    public static final class CREATIVE_POST_RESHOOT extends NoticeBiz {
        public static final CREATIVE_POST_RESHOOT INSTANCE = new CREATIVE_POST_RESHOOT();

        public CREATIVE_POST_RESHOOT() {
            super("creative_post_reshoot");
        }
    }

    public static final class NOVEL_PLUGIN extends NoticeBiz {
        public static final NOVEL_PLUGIN INSTANCE = new NOVEL_PLUGIN();

        public NOVEL_PLUGIN() {
            super("android_novel_plugin");
        }
    }

    public static final class SEARCH_MUTE extends NoticeBiz {
        public static final SEARCH_MUTE INSTANCE = new SEARCH_MUTE();

        public SEARCH_MUTE() {
            super("search_mute");
        }
    }

    public static final class SEARCH_WIDGET_GUIDE extends NoticeBiz {
        public static final SEARCH_WIDGET_GUIDE INSTANCE = new SEARCH_WIDGET_GUIDE();

        public SEARCH_WIDGET_GUIDE() {
            super("android_search_widget_guide");
        }
    }

    public NoticeBiz(String str) {
        this.LIZ = str;
    }
}
