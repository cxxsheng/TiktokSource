package com.ss.android.ugc.aweme.services.social.composer;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.services.social.composer.slabs.BizData;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Canvas;
import com.ss.android.ugc.aweme.services.social.composer.slabs.CustomSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Filter;
import com.ss.android.ugc.aweme.services.social.composer.slabs.FlashSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.HashTagSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Images;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Import;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InfoSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.InteractArea;
import com.ss.android.ugc.aweme.services.social.composer.slabs.LyricSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.MentionSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mob;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Music;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Mv;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PoiSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.PublishConfig;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Sticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.Subtitle;
import com.ss.android.ugc.aweme.services.social.composer.slabs.TextSticker;
import com.ss.android.ugc.aweme.services.social.composer.slabs.UiConfig;
import com.ss.ugc.aweme.richtext.RichText;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "请使用EditComposerDsl创建Composer，并使用IComposerService.startEditor打开编辑页")
/* loaded from: classes5.dex */
public final class VideoComposer implements Slab, Serializable {
    public static final EditType EditType = new EditType();
    public BizData bizData;
    public Canvas canvas;
    public String cover;
    public String creationId;
    public boolean disableSaveLocal;
    public String editType;
    public Filter filter;
    public Long firstClickTime;
    public ComposerFrom from;
    public boolean hdr;
    public Images images;

    /* renamed from: import, reason: not valid java name */
    public Import f54import;
    public InteractArea interactArea;
    public boolean isStory;
    public boolean landingBack;
    public Mob mob;
    public Music music;
    public Mv mv;
    public boolean notSaveDraft;
    public PublishConfig publishConfig;
    public RichText richText;
    public Subtitle subtitle;
    public UiConfig uiConfig;
    public ArrayList<Sticker> stickers = new ArrayList<>();
    public String title = "";

    public static final class EditType {
    }

    public final BizData getBizData() {
        return this.bizData;
    }

    public final Canvas getCanvas() {
        return this.canvas;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCreationId() {
        return this.creationId;
    }

    public final boolean getDisableSaveLocal() {
        return this.disableSaveLocal;
    }

    public final String getEditType() {
        return this.editType;
    }

    public final Filter getFilter() {
        return this.filter;
    }

    public final Long getFirstClickTime() {
        return this.firstClickTime;
    }

    public final ComposerFrom getFrom() {
        return this.from;
    }

    public final boolean getHdr() {
        return this.hdr;
    }

    public final Images getImages() {
        return this.images;
    }

    public final Import getImport() {
        return this.f54import;
    }

    public final InteractArea getInteractArea() {
        return this.interactArea;
    }

    public final boolean getLandingBack() {
        return this.landingBack;
    }

    public final Mob getMob() {
        return this.mob;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final Mv getMv() {
        return this.mv;
    }

    public final boolean getNotSaveDraft() {
        return this.notSaveDraft;
    }

    public final PublishConfig getPublishConfig() {
        return this.publishConfig;
    }

    public final RichText getRichText() {
        return this.richText;
    }

    public final ArrayList<Sticker> getStickers() {
        return this.stickers;
    }

    public final Subtitle getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final UiConfig getUiConfig() {
        return this.uiConfig;
    }

    public final boolean isStory() {
        return this.isStory;
    }

    public VideoComposer() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.creationId = string;
        this.landingBack = true;
        this.firstClickTime = 0L;
        this.editType = UGCMonitor.TYPE_VIDEO;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setDisableSaveLocal(boolean z) {
        this.disableSaveLocal = z;
    }

    public final void setEditType(String str) {
        this.editType = str;
    }

    public final void setFirstClickTime(Long l) {
        this.firstClickTime = l;
    }

    public final void setFrom(ComposerFrom composerFrom) {
        this.from = composerFrom;
    }

    public final void setHdr(boolean z) {
        this.hdr = z;
    }

    public final void setLandingBack(boolean z) {
        this.landingBack = z;
    }

    public final void setNotSaveDraft(boolean z) {
        this.notSaveDraft = z;
    }

    public final void setStory(boolean z) {
        this.isStory = z;
    }

    public final void setCreationId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.creationId = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }

    public final BizData bizData(Function1<? super BizData, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        BizData bizData = new BizData();
        initSlab(bizData, init);
        return bizData;
    }

    public final Canvas canvas(Function1<? super Canvas, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Canvas canvas = new Canvas();
        initSlab(canvas, init);
        return canvas;
    }

    public final CustomSticker customSticker(Function1<? super CustomSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        CustomSticker customSticker = new CustomSticker();
        initSticker(customSticker, init);
        return customSticker;
    }

    public final Filter filter(Function1<? super Filter, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Filter filter = new Filter();
        initSlab(filter, init);
        return filter;
    }

    public final FlashSticker flashSticker(Function1<? super FlashSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FlashSticker flashSticker = new FlashSticker();
        initSticker(flashSticker, init);
        return flashSticker;
    }

    public final HashTagSticker hashTagSticker(Function1<? super HashTagSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        HashTagSticker hashTagSticker = new HashTagSticker();
        initSticker(hashTagSticker, init);
        return hashTagSticker;
    }

    public final Images images(Function1<? super Images, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Images images = new Images();
        initSlab(images, init);
        return images;
    }

    /* renamed from: import, reason: not valid java name */
    public final Import m963import(Function1<? super Import, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Import r0 = new Import();
        initSlab(r0, init);
        return r0;
    }

    public final InfoSticker infoSticker(Function1<? super InfoSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InfoSticker infoSticker = new InfoSticker();
        initSticker(infoSticker, init);
        return infoSticker;
    }

    public final InteractArea interactArea(Function1<? super InteractArea, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        InteractArea interactArea = new InteractArea();
        initSlab(interactArea, init);
        return interactArea;
    }

    public final InfoSticker lyricSticker(Function1<? super LyricSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        LyricSticker lyricSticker = new LyricSticker();
        initSticker(lyricSticker, init);
        return lyricSticker;
    }

    public final MentionSticker mentionSticker(Function1<? super MentionSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MentionSticker mentionSticker = new MentionSticker();
        initSticker(mentionSticker, init);
        return mentionSticker;
    }

    public final Mob mob(Function1<? super Mob, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Mob mob = new Mob();
        initSlab(mob, init);
        return mob;
    }

    public final Music music(Function1<? super Music, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Music music = new Music();
        initSlab(music, init);
        return music;
    }

    public final Mv mv(Function1<? super Mv, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Mv mv = new Mv();
        initSlab(mv, init);
        return mv;
    }

    public final PoiSticker poiSticker(Function1<? super PoiSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PoiSticker poiSticker = new PoiSticker();
        initSticker(poiSticker, init);
        return poiSticker;
    }

    public final PublishConfig publishConfig(Function1<? super PublishConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        PublishConfig publishConfig = new PublishConfig();
        initSlab(publishConfig, init);
        return publishConfig;
    }

    public final Subtitle subtitle(Function1<? super Subtitle, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        Subtitle subtitle = new Subtitle();
        initSlab(subtitle, init);
        return subtitle;
    }

    public final TextSticker textSticker(Function1<? super TextSticker, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextSticker textSticker = new TextSticker();
        initSticker(textSticker, init);
        return textSticker;
    }

    public final UiConfig uiConfig(Function1<? super UiConfig, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        UiConfig uiConfig = new UiConfig();
        initSlab(uiConfig, init);
        return uiConfig;
    }

    public final RichText richText(Function1<? super RichText, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        RichText richText = new RichText(new ArrayList(), null, null, null, null, null, null, null);
        init.invoke(richText);
        this.richText = richText;
        return richText;
    }

    private final <T extends Sticker> T initSticker(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.stickers.add(t2);
        return t2;
    }

    private final <T extends Slab> T initSlab(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        if (t2 instanceof Canvas) {
            this.canvas = (Canvas) t2;
        } else {
            if (t2 instanceof Images) {
                this.images = (Images) t2;
                return t2;
            }
            if (t2 instanceof Import) {
                this.f54import = (Import) t2;
                return t2;
            }
            if (t2 instanceof BizData) {
                this.bizData = (BizData) t2;
                return t2;
            }
            if (t2 instanceof Music) {
                this.music = (Music) t2;
                return t2;
            }
            if (t2 instanceof Mob) {
                this.mob = (Mob) t2;
                return t2;
            }
            if (t2 instanceof Subtitle) {
                this.subtitle = (Subtitle) t2;
                return t2;
            }
            if (t2 instanceof InteractArea) {
                this.interactArea = (InteractArea) t2;
                return t2;
            }
            if (t2 instanceof UiConfig) {
                this.uiConfig = (UiConfig) t2;
                return t2;
            }
            if (t2 instanceof PublishConfig) {
                this.publishConfig = (PublishConfig) t2;
                return t2;
            }
            if (t2 instanceof Filter) {
                this.filter = (Filter) t2;
                return t2;
            }
            if (t2 instanceof Mv) {
                this.mv = (Mv) t2;
                return t2;
            }
        }
        return t2;
    }
}
