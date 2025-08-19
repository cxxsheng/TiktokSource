package com.ss.android.ugc.aweme.shortvideo.subtitle;

import X.C0S1H;
import X.C1776250wDM;
import X.C1FEY;
import X.C1G59;
import X.C409090FuC;
import X.C712410RqG;
import X.C715310Ruw;
import X.C727810Sa0;
import Y.AComparatorS70S0000000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerInfoStickerBuffer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoCutInfo;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleApi;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleTextView;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VEUtils;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleExtentionsKt {
    public static String LIZ = "";
    public static final HashMap<Integer, StickerItemModel> LIZIZ = new HashMap<>();
    public static final HashMap<String, StickerItemModel> LIZJ = new HashMap<>();

    public static final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        String str = C1FEY.LIZ;
        sb.append(str);
        sb.append("output.aac");
        FileUtils.LJIJI(new File(StringBuilderCache.release(sb)).getPath());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("origin.aac");
        FileUtils.LJIJI(new File(StringBuilderCache.release(sb2)).getPath());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("outputmix.aac");
        FileUtils.LJIJI(new File(StringBuilderCache.release(sb3)).getPath());
    }

    public static final void LJFF(C0S1H veEditor) {
        Intrinsics.checkNotNullParameter(veEditor, "veEditor");
        C715310Ruw.LIZLLL("", veEditor, AFLambdaS373S0000000_17.get$arr$(62));
    }

    public static final String LJ(List<String> videoPath) {
        Intrinsics.checkNotNullParameter(videoPath, "videoPath");
        for (String str : videoPath) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1FEY.LIZ);
            sb.append("origin");
            String fileBestStreamAudio = VEUtils.getFileBestStreamAudio(str, new File(StringBuilderCache.release(sb)).getPath());
            if (fileBestStreamAudio != null) {
                return fileBestStreamAudio;
            }
        }
        return null;
    }

    public static final List<C727810Sa0> LIZLLL(EditPreviewInfo editPreviewInfo) {
        C727810Sa0 c727810Sa0;
        Intrinsics.checkNotNullParameter(editPreviewInfo, "editPreviewInfo");
        List<EditVideoSegment> videoList = editPreviewInfo.getVideoList();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(videoList, 10));
        for (EditVideoSegment editVideoSegment : videoList) {
            if (editVideoSegment.getVideoCutInfo() != null) {
                String videoPath = editVideoSegment.getVideoPath();
                VideoCutInfo videoCutInfo = editVideoSegment.getVideoCutInfo();
                Intrinsics.checkNotNull(videoCutInfo);
                long start = videoCutInfo.getStart();
                VideoCutInfo videoCutInfo2 = editVideoSegment.getVideoCutInfo();
                Intrinsics.checkNotNull(videoCutInfo2);
                long end = videoCutInfo2.getEnd();
                VideoCutInfo videoCutInfo3 = editVideoSegment.getVideoCutInfo();
                Intrinsics.checkNotNull(videoCutInfo3);
                c727810Sa0 = new C727810Sa0(start, videoPath, videoCutInfo3.getSpeed(), end);
            } else {
                c727810Sa0 = new C727810Sa0(-1L, editVideoSegment.getVideoPath(), 1.0f, -1L);
            }
            arrayList.add(c727810Sa0);
        }
        return arrayList;
    }

    public static final void LIZJ(final String vid, final String aid) {
        Intrinsics.checkNotNullParameter(vid, "vid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        if (TextUtils.isEmpty(aid)) {
            return;
        }
        C715310Ruw.LJ("", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt$feedbackSubtitles$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                HashMap<String, StickerItemModel> map = SubtitleExtentionsKt.LIZJ;
                if (!map.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Set<Map.Entry<String, StickerItemModel>> setEntrySet = map.entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    Iterator<T> it = setEntrySet.iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        if (((StickerItemModel) entry.getValue()).isSubtitle()) {
                            Object value = entry.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                            arrayList.add(new Utterance((StickerItemModel) value));
                        }
                    }
                    if (arrayList.size() > 1) {
                        CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS70S0000000_17(5));
                    }
                    SubtitleApi.LIZ.getClass();
                    SubtitleApi subtitleApiLIZ = SubtitleApi.Companion.LIZ();
                    String str = vid;
                    subtitleApiLIZ.feedback(str, aid, SubtitleExtentionsKt.LIZ, new C409090FuC(str, arrayList));
                    SubtitleExtentionsKt.LIZJ.clear();
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static final int LIZIZ(List<C727810Sa0> segmentList, long[] boundary, String str) {
        Intrinsics.checkNotNullParameter(segmentList, "segmentList");
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        int size = ((ArrayList) segmentList).size();
        String[] strArr = new String[size];
        long[] jArr = new long[size];
        long[] jArr2 = new long[size];
        float[] fArr = new float[size];
        int i = 0;
        for (C727810Sa0 c727810Sa0 : segmentList) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C727810Sa0 c727810Sa02 = c727810Sa0;
            strArr[i] = c727810Sa02.LIZ;
            jArr[i] = c727810Sa02.LIZIZ;
            jArr2[i] = c727810Sa02.LIZJ;
            fArr[i] = c727810Sa02.LIZLLL;
            i = i2;
        }
        return VEUtils.detachAudioFromVideos(str, strArr, jArr, jArr2, boundary[0], boundary[1], fArr, 1, 88200, 16000, VEUtils.CompatibleMode.Fill_silence);
    }

    public static final void LJI(C712410RqG editorPro, Context context, final VideoPublishEditModel model, final AbstractMap map) {
        Intrinsics.checkNotNullParameter(editorPro, "editorPro");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(map, "map");
        if (!model.hasSubtitle()) {
            return;
        }
        final WeakReference weakReference = new WeakReference(context);
        int iLJIJJ = editorPro.LJII().LIZ().LJIJJ(new INLEListenerInfoStickerBuffer(weakReference, model, map) { // from class: X.0Sa1
            public final WeakReference<Context> LIZ;
            public final VideoPublishEditModel LIZIZ;
            public final AbstractMap<String, StickerItemModel> LIZJ;

            @Override // com.bytedance.ies.nle.editor_jni.INLEListenerInfoStickerBuffer
            public final Bitmap LIZ(String uuid) {
                String text;
                Intrinsics.checkNotNullParameter(uuid, "uuid");
                Context context2 = this.LIZ.get();
                if (context2 == null) {
                    return null;
                }
                if (this.LIZJ.get(uuid) == null) {
                    C0S4V.LIZ(this.LIZIZ.infoStickerModel, this.LIZJ);
                    if (this.LIZJ.get(uuid) == null) {
                        return null;
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onGetBuffer subtitle uuid=");
                sb.append(uuid);
                sb.append(", text=");
                StickerItemModel stickerItemModel = this.LIZJ.get(uuid);
                if (stickerItemModel != null) {
                    text = stickerItemModel.getText();
                } else {
                    text = null;
                }
                sb.append(text);
                StringBuilderCache.release(sb);
                StickerItemModel stickerItemModel2 = this.LIZJ.get(uuid);
                Intrinsics.checkNotNull(stickerItemModel2);
                String text2 = stickerItemModel2.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                VideoPublishEditModel model2 = this.LIZIZ;
                Intrinsics.checkNotNullParameter(model2, "model");
                SubtitleTextView subtitleTextView = new SubtitleTextView(context2, null);
                subtitleTextView.setText(text2);
                subtitleTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fontType:");
                sb2.append(model2.infoStickerModel.mFontType);
                sb2.append(" color:");
                sb2.append(model2.infoStickerModel.mColor);
                sb2.append(" bgModel:");
                sb2.append(model2.infoStickerModel.mBgMode);
                sb2.append(" align:");
                sb2.append(model2.infoStickerModel.mAlign);
                c743850Szs.LJIILLIIL("subtitle", "getBuffer", StringBuilderCache.release(sb2));
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                String str = model2.infoStickerModel.mFontType;
                c0t36LJIIIIZZ.getClass();
                if (C0T36.LJIIJ(str) == null) {
                    C0T36.LJIIIIZZ().LJI();
                }
                InfoStickerModel infoStickerModel = model2.infoStickerModel;
                if (infoStickerModel.mFontType == null) {
                    infoStickerModel.mFontType = C0T36.LJIIIIZZ().LIZLLL(1);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fontTypeNull new fontType:");
                    sb3.append(model2.infoStickerModel.mFontType);
                    c743850Szs.LJIILLIIL("subtitle", "getBuffer", StringBuilderCache.release(sb3));
                }
                C0T36.LJIIIIZZ().LJIJ(1, model2.infoStickerModel.mFontType);
                String str2 = model2.infoStickerModel.mFontType;
                Intrinsics.checkNotNull(str2);
                subtitleTextView.setFontType(str2);
                TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(model2.infoStickerModel.mBgMode);
                Intrinsics.checkNotNullExpressionValue(fillMode, "getFillMode(...)");
                subtitleTextView.LIZJ(model2.infoStickerModel.mColor, fillMode);
                subtitleTextView.setAligin(model2.infoStickerModel.mAlign);
                subtitleTextView.measure(View.MeasureSpec.makeMeasureSpec(640, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(subtitleTextView.getMeasuredWidth(), subtitleTextView.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                subtitleTextView.layout(0, 0, subtitleTextView.getMeasuredWidth(), subtitleTextView.getMeasuredHeight());
                subtitleTextView.draw(canvas);
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "contextRef");
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(map, "map");
                this.LIZ = weakReference;
                this.LIZIZ = model;
                this.LIZJ = map;
            }
        });
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInfoStickerBufferCallback ret=");
        sb.append(iLJIJJ);
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
    }
}
