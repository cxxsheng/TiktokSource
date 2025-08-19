package com.ss.android.ugc.aweme.emoji.similaremoji;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class EmojiDetailParams {
    public Context LIZ;
    public int LIZJ;
    public int LIZLLL;
    public long LJ;
    public long LJFF;
    public UrlModel LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public String LJIIL;
    public String LJIILIIL;
    public long LJIILL;
    public long LJIILLIIL;
    public Function0<Unit> LJIIZILJ;
    public long LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public int LJIJJLI;
    public boolean LJIL;
    public boolean LJJI;
    public Function5<? super BaseEmoji, ? super Author, ? super Long, ? super Integer, ? super String, Unit> LJJII;
    public Function1<? super BaseEmoji, Unit> LJJIII;
    public Function0<Unit> LJJIIJ;
    public WeakReference<LifecycleOwner> LJJIIJZLJL;
    public int LJJIJ;
    public long LJJIJIIJI;
    public String LJJIJIIJIL;
    public HashMap<String, String> LJJIJL;
    public Emoji LIZIZ = new Emoji();
    public boolean LJIILJJIL = true;
    public String LJJ = "";
    public Scene LJJIFFI = Scene.IM;
    public boolean LJJIIZ = true;
    public String LJJIIZI = "";
    public String LJJIJIL = "";

    public static final class Builder {
        public final EmojiDetailParams LIZ = new EmojiDetailParams();

        public final EmojiDetailParams build() {
            return this.LIZ;
        }

        public final Builder callerType(int i) {
            this.LIZ.LIZLLL = i;
            return this;
        }

        public final void LIZ(Scene scene) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            EmojiDetailParams emojiDetailParams = this.LIZ;
            emojiDetailParams.getClass();
            emojiDetailParams.LJJIFFI = scene;
        }

        public final Builder commentEnterFrom(String commentEnterFrom) {
            Intrinsics.checkNotNullParameter(commentEnterFrom, "commentEnterFrom");
            this.LIZ.LJIILIIL = commentEnterFrom;
            return this;
        }

        public final Builder context(Context ctx) {
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            EmojiDetailParams emojiDetailParams = this.LIZ;
            emojiDetailParams.getClass();
            emojiDetailParams.LIZ = ctx;
            return this;
        }

        public final Builder enterMethod(String enterMethod) {
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            this.LIZ.LJIIJJI = enterMethod;
            return this;
        }

        public final Builder emoji(Emoji emoji) {
            Intrinsics.checkNotNullParameter(emoji, "emoji");
            EmojiDetailParams emojiDetailParams = this.LIZ;
            emojiDetailParams.getClass();
            emojiDetailParams.LIZIZ = emoji;
            this.LIZ.LIZJ = emoji.getStickerType();
            this.LIZ.LJ = emoji.getResourcesId();
            this.LIZ.LJFF = emoji.getId();
            EmojiDetailParams emojiDetailParams2 = this.LIZ;
            UrlModel animateUrl = emoji.getAnimateUrl();
            if (animateUrl == null) {
                animateUrl = emoji.getStaticUrl();
            }
            emojiDetailParams2.LJI = animateUrl;
            this.LIZ.LJII = emoji.getDisplayName();
            this.LIZ.LJIIIIZZ = emoji.getAuthorId();
            this.LIZ.LJIIIZ = emoji.getSingleHeyCanId();
            return this;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Scene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scene[] $VALUES;
        public static final Scene COMMENT;
        public static final Scene IM;

        public static EnumEntries<Scene> getEntries() {
            return $ENTRIES;
        }

        public static Scene[] values() {
            return (Scene[]) $VALUES.clone();
        }

        static {
            Scene scene = new Scene("COMMENT", 0);
            COMMENT = scene;
            Scene scene2 = new Scene("IM", 1);
            IM = scene2;
            Scene[] sceneArr = {scene, scene2};
            $VALUES = sceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sceneArr);
        }

        public static Scene valueOf(String str) {
            return (Scene) Enum.valueOf(Scene.class, str);
        }

        public Scene(String str, int i) {
        }
    }
}
