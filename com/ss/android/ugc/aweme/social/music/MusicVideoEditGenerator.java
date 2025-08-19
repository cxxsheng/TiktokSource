package com.ss.android.ugc.aweme.social.music;

import X.AnonymousClass0108;
import X.C189300hM;
import Y.AOSubscribeS50S1200000_12;
import Y.AOSubscribeS762S0100000_9;
import Y.AOSubscribeS763S0100000_12;
import Y.AOSubscribeS82S1100000_9;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.social.GenerateStickerConfig;
import com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator;
import com.ss.android.ugc.aweme.services.social.SocialVideoType;
import com.ss.android.ugc.aweme.services.social.StoryPublishInfo;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes5.dex */
public final class MusicVideoEditGenerator implements ISocialVideoEditGenerator {
    public static final String LJIIIZ;
    public final Context LIZ;
    public final String LIZIZ;
    public final MusicModel LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final String LJI;
    public final String LJII;
    public final Lazy LJIIIIZZ;

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditStickerGenerator
    public final Observable<Map<String, Effect>> getAnimations() {
        Observable<Map<String, Effect>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0244
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Map<String, Effect>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNext(MapsKt__MapsKt.emptyMap());
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditStickerGenerator
    public final Observable<List<GenerateStickerConfig>> getCustomStickers() {
        Observable<List<GenerateStickerConfig>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.024T
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<GenerateStickerConfig>> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                it.onNext(CollectionsKt__CollectionsKt.emptyList());
                it.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditStickerGenerator
    public final Observable<List<GenerateStickerConfig>> getHashTagStickers() {
        Observable<List<GenerateStickerConfig>> observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.024U
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<GenerateStickerConfig>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                emitter.onNext(CollectionsKt__CollectionsKt.emptyList());
                emitter.onComplete();
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditStickerGenerator
    public final Observable<List<Effect>> getEffects() {
        Observable<List<Effect>> observableCreate = Observable.create(new AOSubscribeS82S1100000_9(this, LJIIIZ, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditStickerGenerator
    public final Observable<List<GenerateStickerConfig>> getInfoStickers() {
        Observable<List<GenerateStickerConfig>> observableCreate = Observable.create(new AOSubscribeS763S0100000_12(this, 18));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditStickerGenerator
    public final Observable<Map<String, Effect>> getLyricStickerFont() {
        Observable<Map<String, Effect>> observableCreate = Observable.create(new AOSubscribeS762S0100000_9(this, 12));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditMusicGenerator
    public final Observable<Music> getMusic() {
        Observable<Music> observableCreate = Observable.create(new AOSubscribeS763S0100000_12(this, 19));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.social.ISocialVideoEditGenerator
    public final SocialVideoType getVideoType() {
        String str;
        if (Intrinsics.areEqual(this.LJ, "homepage_familiar")) {
            return new SocialVideoType(11, "others_share", "homepage_familiar", "click_music_template", "", "", false, 5, null);
        }
        if (TextUtils.isEmpty(this.LJI)) {
            str = "music_share";
        } else {
            str = this.LJI;
        }
        return new SocialVideoType(11, str, this.LJ, "", "", "", false, 5, null);
    }

    @Override // com.ss.android.ugc.aweme.services.social.IVideoEditStickerGenerator
    public final Observable<List<GenerateStickerConfig>> getTextStickers() {
        String strSubstring;
        String stringValue = ABManager.getInstance().getStringValue(true, "studio_music_detail_share_to_story_video_text", 31744, "");
        TextExtraStruct textExtraStruct = new TextExtraStruct();
        textExtraStruct.setStart(0);
        textExtraStruct.setEnd(stringValue.length());
        textExtraStruct.setType(1);
        if (stringValue.length() > 1) {
            Intrinsics.checkNotNull(stringValue);
            strSubstring = stringValue.substring(1, stringValue.length());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = stringValue;
        }
        textExtraStruct.setHashTagName(strSubstring);
        Observable<List<GenerateStickerConfig>> observableCreate = Observable.create(new AOSubscribeS50S1200000_12(this, CollectionsKt__CollectionsJVMKt.listOf(textExtraStruct), stringValue, 2));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    static {
        String stringValue = ABManager.getInstance().getStringValue(true, "studio_music_story_pgc_cover_effect_id", 31744, "1140748");
        if (Intrinsics.areEqual(C189300hM.LIZ(), "")) {
            Intrinsics.checkNotNull(stringValue);
        } else {
            Intrinsics.checkNotNull(stringValue);
            Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(stringValue);
            if (intOrNull != null) {
                intOrNull.intValue();
            }
        }
        String stringValue2 = ABManager.getInstance().getStringValue(true, "studio_music_story_ugc_cover_effect_id", 31744, "1140750");
        if (Intrinsics.areEqual(C189300hM.LIZ(), "")) {
            Intrinsics.checkNotNull(stringValue2);
        } else {
            Intrinsics.checkNotNull(stringValue2);
            Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(stringValue2);
            if (intOrNull2 != null) {
                intOrNull2.intValue();
            }
        }
        String stringValue3 = ABManager.getInstance().getStringValue(true, "studio_music_story_lyrics_effect_id", 31744, "1140832");
        if (Intrinsics.areEqual(C189300hM.LIZ(), "")) {
            Intrinsics.checkNotNull(stringValue3);
        } else {
            Intrinsics.checkNotNull(stringValue3);
            Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(stringValue3);
            if (intOrNull3 != null) {
                intOrNull3.intValue();
            }
        }
        String stringValue4 = ABManager.getInstance().getStringValue(true, "studio_music_story_cover_animation_effect_id", 31744, "1141098");
        if (Intrinsics.areEqual(C189300hM.LIZ(), "")) {
            Intrinsics.checkNotNull(stringValue4);
        } else {
            Intrinsics.checkNotNull(stringValue4);
            Integer intOrNull4 = StringsKt__StringNumberConversionsKt.toIntOrNull(stringValue4);
            if (intOrNull4 != null) {
                intOrNull4.intValue();
            }
        }
        LJIIIZ = AnonymousClass0108.LIZ();
    }

    public MusicVideoEditGenerator(Context context, String musicFile, MusicModel musicModel, String coverPath, String enterFrom, int i, String shootWay, StoryPublishInfo storyPublishInfo, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(musicFile, "musicFile");
        Intrinsics.checkNotNullParameter(musicModel, "musicModel");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        Intrinsics.checkNotNullParameter(storyPublishInfo, "storyPublishInfo");
        this.LIZ = context;
        this.LIZIZ = musicFile;
        this.LIZJ = musicModel;
        this.LIZLLL = coverPath;
        this.LJ = enterFrom;
        this.LJFF = i;
        this.LJI = shootWay;
        this.LJII = str;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 319));
    }
}
