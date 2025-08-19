package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import com.ss.ugc.aweme.creation.base.GestureSupport;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PackComposer implements Slab, Serializable, ClipCreateParams {
    public ImageAdjustComposer adjust;
    public AdvancedEditorComposer advancedEditComposer;
    public AICreationComposer aiCreationComposer;
    public FilterComposer filter;
    public GenericTemplateComposer genericTemplateComposer;
    public GestureSupport gestureSupport;
    public ImageTemplateComposer imageTemplateComposer;
    public List<? extends InteractStickerStruct> interactStickers;
    public Boolean isCanvasEqualRenderCanvas;
    public Boolean isForce9to16Mode;
    public boolean isMemory;
    public LivePhotoComposer livePhotoComposer;
    public MvThemeComposer mvThemeComposer;
    public String nleString;
    public StickersComposer stickers;
    public SyntheticDataComposer syntheticDataComposer;
    public TextComposer text;
    public transient Object thePack;
    public String uuid;
    public VideoTransNoteComposer videoTransNoteComposer;
    public List<ClipComposer> clips = new ArrayList();
    public List<ExternalTrackComposer> externalTracks = new ArrayList();
    public InfiniPackMode type = InfiniPackMode.NONE;

    public final ImageAdjustComposer getAdjust() {
        return this.adjust;
    }

    public final AdvancedEditorComposer getAdvancedEditComposer() {
        return this.advancedEditComposer;
    }

    public final AICreationComposer getAiCreationComposer() {
        return this.aiCreationComposer;
    }

    public final List<ClipComposer> getClips() {
        return this.clips;
    }

    public final List<ExternalTrackComposer> getExternalTracks() {
        return this.externalTracks;
    }

    public final FilterComposer getFilter() {
        return this.filter;
    }

    public final GenericTemplateComposer getGenericTemplateComposer() {
        return this.genericTemplateComposer;
    }

    public final GestureSupport getGestureSupport() {
        return this.gestureSupport;
    }

    public final ImageTemplateComposer getImageTemplateComposer() {
        return this.imageTemplateComposer;
    }

    public final List<InteractStickerStruct> getInteractStickers() {
        return this.interactStickers;
    }

    public final LivePhotoComposer getLivePhotoComposer() {
        return this.livePhotoComposer;
    }

    public final MvThemeComposer getMvThemeComposer() {
        return this.mvThemeComposer;
    }

    public final String getNleString() {
        return this.nleString;
    }

    public final StickersComposer getStickers() {
        return this.stickers;
    }

    public final SyntheticDataComposer getSyntheticDataComposer() {
        return this.syntheticDataComposer;
    }

    public final TextComposer getText() {
        return this.text;
    }

    public final Object getThePack() {
        return this.thePack;
    }

    public final InfiniPackMode getType() {
        return this.type;
    }

    public final String getUuid() {
        return this.uuid;
    }

    public final VideoTransNoteComposer getVideoTransNoteComposer() {
        return this.videoTransNoteComposer;
    }

    public final Boolean isCanvasEqualRenderCanvas() {
        return this.isCanvasEqualRenderCanvas;
    }

    public final Boolean isForce9to16Mode() {
        return this.isForce9to16Mode;
    }

    public final boolean isMemory() {
        return this.isMemory;
    }

    public PackComposer() {
        Boolean bool = Boolean.FALSE;
        this.isForce9to16Mode = bool;
        this.isCanvasEqualRenderCanvas = bool;
    }

    public final void setCanvasEqualRenderCanvas(Boolean bool) {
        this.isCanvasEqualRenderCanvas = bool;
    }

    public final void setForce9to16Mode(Boolean bool) {
        this.isForce9to16Mode = bool;
    }

    public final void setGestureSupport(GestureSupport gestureSupport) {
        this.gestureSupport = gestureSupport;
    }

    public final void setInteractStickers(List<? extends InteractStickerStruct> list) {
        this.interactStickers = list;
    }

    public final void setMemory(boolean z) {
        this.isMemory = z;
    }

    public final void setNleString(String str) {
        this.nleString = str;
    }

    public final void setSyntheticDataComposer(SyntheticDataComposer syntheticDataComposer) {
        this.syntheticDataComposer = syntheticDataComposer;
    }

    public final void setThePack(Object obj) {
        this.thePack = obj;
    }

    public final void setUuid(String str) {
        this.uuid = str;
    }

    public final void setType(InfiniPackMode infiniPackMode) {
        Intrinsics.checkNotNullParameter(infiniPackMode, "<set-?>");
        this.type = infiniPackMode;
    }

    public final void addClip(ClipComposer init) {
        Intrinsics.checkNotNullParameter(init, "init");
        this.clips.add(init);
    }

    public final AdvancedEditorComposer advancedEditor(Function1<? super AdvancedEditorComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AdvancedEditorComposer advancedEditorComposer = new AdvancedEditorComposer();
        initAdvancedEditor(advancedEditorComposer, init);
        return advancedEditorComposer;
    }

    public final AICreationComposer aiCreationComposer(Function1<? super AICreationComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        AICreationComposer aICreationComposer = new AICreationComposer();
        initAICreation(aICreationComposer, init);
        return aICreationComposer;
    }

    public final ClipComposer clip(Function1<? super ClipComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ClipComposer clipComposer = new ClipComposer();
        initClip(clipComposer, init);
        return clipComposer;
    }

    public final FilterComposer filter(Function1<? super FilterComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        FilterComposer filterComposer = new FilterComposer();
        initFilter(filterComposer, init);
        return filterComposer;
    }

    public final GenericTemplateComposer genericTemplate(Function1<? super GenericTemplateComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        GenericTemplateComposer genericTemplateComposer = new GenericTemplateComposer();
        initGenericTemplate(genericTemplateComposer, init);
        return genericTemplateComposer;
    }

    public final ImageAdjustComposer imageAdjust(Function1<? super ImageAdjustComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImageAdjustComposer imageAdjustComposer = new ImageAdjustComposer();
        initImageAdjust(imageAdjustComposer, init);
        return imageAdjustComposer;
    }

    public final ImageTemplateComposer imageTemplate(Function1<? super ImageTemplateComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        ImageTemplateComposer imageTemplateComposer = new ImageTemplateComposer();
        initImageTemplate(imageTemplateComposer, init);
        return imageTemplateComposer;
    }

    public final LivePhotoComposer livePhoto(Function1<? super LivePhotoComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        LivePhotoComposer livePhotoComposer = new LivePhotoComposer();
        initLivePhoto(livePhotoComposer, init);
        return livePhotoComposer;
    }

    public final MvThemeComposer mvThemeComposer(Function1<? super MvThemeComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        MvThemeComposer mvThemeComposer = new MvThemeComposer();
        initMvThemeCreation(mvThemeComposer, init);
        return mvThemeComposer;
    }

    public final StickersComposer stickers(Function1<? super StickersComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        StickersComposer stickersComposer = new StickersComposer();
        initStickers(stickersComposer, init);
        return stickersComposer;
    }

    public final SyntheticDataComposer syntheticData(Function1<? super SyntheticDataComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        SyntheticDataComposer syntheticDataComposer = new SyntheticDataComposer();
        initSyntheticDataComposer(syntheticDataComposer, init);
        return syntheticDataComposer;
    }

    public final TextComposer text(Function1<? super TextComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        TextComposer textComposer = new TextComposer();
        initText(textComposer, init);
        return textComposer;
    }

    public final VideoTransNoteComposer videoTransNoteComposer(Function1<? super VideoTransNoteComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        VideoTransNoteComposer videoTransNoteComposer = new VideoTransNoteComposer();
        initVideoTransNote(videoTransNoteComposer, init);
        return videoTransNoteComposer;
    }

    private final <T extends AICreationComposer> T initAICreation(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.aiCreationComposer = t2;
        return t2;
    }

    private final <T extends AdvancedEditorComposer> T initAdvancedEditor(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.advancedEditComposer = t2;
        return t2;
    }

    private final <T extends FilterComposer> T initFilter(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.filter = t2;
        return t2;
    }

    private final <T extends GenericTemplateComposer> T initGenericTemplate(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.genericTemplateComposer = t2;
        return t2;
    }

    private final <T extends ImageAdjustComposer> T initImageAdjust(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.adjust = t2;
        return t2;
    }

    private final <T extends ImageTemplateComposer> T initImageTemplate(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.imageTemplateComposer = t2;
        return t2;
    }

    private final <T extends LivePhotoComposer> T initLivePhoto(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.livePhotoComposer = t2;
        return t2;
    }

    private final <T extends MvThemeComposer> T initMvThemeCreation(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.mvThemeComposer = t2;
        return t2;
    }

    private final <T extends StickersComposer> T initStickers(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.stickers = t2;
        return t2;
    }

    private final <T extends SyntheticDataComposer> T initSyntheticDataComposer(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.syntheticDataComposer = t2;
        return t2;
    }

    private final <T extends TextComposer> T initText(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.text = t2;
        return t2;
    }

    private final <T extends VideoTransNoteComposer> T initVideoTransNote(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.videoTransNoteComposer = t2;
        return t2;
    }

    private final <T extends ClipComposer> T initClip(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.clips.add(t2);
        return t2;
    }

    private final <T extends ExternalTrackComposer> T initExternalTrackComposer(T t2, Function1<? super T, Unit> function1) {
        function1.invoke(t2);
        this.externalTracks.add(t2);
        return t2;
    }

    public final ExternalTrackComposer externalTrack(String trackName, Function1<? super ExternalTrackComposer, Unit> init) {
        Intrinsics.checkNotNullParameter(trackName, "trackName");
        Intrinsics.checkNotNullParameter(init, "init");
        ExternalTrackComposer externalTrackComposer = new ExternalTrackComposer(trackName);
        initExternalTrackComposer(externalTrackComposer, init);
        return externalTrackComposer;
    }
}
