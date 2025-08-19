package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import X.C0MPM;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DspMusicContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("music_cover")
    public UrlModel coverUrlModel;
    public transient Map<String, String> localExt;

    @SerializedName("music_author_name")
    public String musicAuthorName;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("music_name")
    public String musicName;

    public final UrlModel getCoverUrlModel() {
        return this.coverUrlModel;
    }

    public final Map<String, String> getLocalExt() {
        return this.localExt;
    }

    public final String getMusicAuthorName() {
        return this.musicAuthorName;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getMusicName() {
        return this.musicName;
    }

    public DspMusicContent() {
        this(null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("dsp_music");
        Bundle extras = sharePackageLIZ.getExtras();
        extras.putString("music_id", this.musicId);
        extras.putString("music_name", this.musicName);
        extras.putString("music_author_name", this.musicAuthorName);
        extras.putSerializable("video_cover", this.coverUrlModel);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C0FEA.LIZ(R.string.__res_0x7f114a48));
            sb.append(' ');
            sb.append(this.musicName);
            this.msgHint = StringBuilderCache.release(sb);
            return;
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            this.msgHint = C0FEA.LIZ(R.string.__res_0x7f114a48);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0FEA.LIZ(R.string.__res_0x7f114a47));
        sb2.append(this.musicName);
        this.msgHint = StringBuilderCache.release(sb2);
    }

    public final void setCoverUrlModel(UrlModel urlModel) {
        this.coverUrlModel = urlModel;
    }

    public final void setLocalExt(Map<String, String> map) {
        this.localExt = map;
    }

    public final void setMusicAuthorName(String str) {
        this.musicAuthorName = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setMusicName(String str) {
        this.musicName = str;
    }

    public static final class Companion {
        public final DspMusicContent fromLunaSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            DspMusicContent dspMusicContentFromSharePackage = fromSharePackage(sharePackage);
            dspMusicContentFromSharePackage.type = sharePackage.getExtras().getInt("music_msg_type");
            return dspMusicContentFromSharePackage;
        }

        public final DspMusicContent fromSharePackage(SharePackage sharePackage) {
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            String string = sharePackage.getExtras().getString("music_id");
            String string2 = sharePackage.getExtras().getString("music_name");
            String string3 = sharePackage.getExtras().getString("music_author_name");
            String string4 = sharePackage.getExtras().getString("thumb_url");
            DspMusicContent dspMusicContent = new DspMusicContent(null, null, null, null, null);
            dspMusicContent.setMusicId(string);
            dspMusicContent.setMusicName(string2);
            dspMusicContent.setMusicAuthorName(string3);
            if (string4 != null) {
                UrlModel urlModel = new UrlModel();
                ArrayList arrayList = new ArrayList();
                arrayList.add(string4);
                urlModel.setUrlList(arrayList);
                dspMusicContent.setCoverUrlModel(urlModel);
            }
            boolean z = sharePackage.getExtras().getBoolean("report_music_card_share", false);
            if (z) {
                Pair[] pairArr = new Pair[3];
                pairArr[0] = TuplesKt.to("report_music_card_share", DspMusicContentKt.toIntString(z));
                String str = "";
                String string5 = sharePackage.getExtras().getString("aid", "");
                if (string5 == null) {
                    string5 = "";
                }
                pairArr[1] = TuplesKt.to("aid", string5);
                String strValueOf = String.valueOf(sharePackage.getExtras().getInt("aweme_type", -1));
                if (strValueOf != null) {
                    str = strValueOf;
                }
                pairArr[2] = TuplesKt.to("aweme_type", str);
                dspMusicContent.setLocalExt(MapsKt__MapsKt.mutableMapOf(pairArr));
            }
            return dspMusicContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i != 1) {
            if (i != 2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C0FEA.LIZ(R.string.__res_0x7f114a47));
                sb.append(this.musicName);
                return StringBuilderCache.release(sb);
            }
            return C0FEA.LIZ(R.string.__res_0x7f114a48);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C0FEA.LIZ(R.string.__res_0x7f114a48));
        sb2.append(' ');
        sb2.append(this.musicName);
        return StringBuilderCache.release(sb2);
    }

    public DspMusicContent(String str, String str2, String str3, UrlModel urlModel, Map<String, String> map) {
        this.musicId = str;
        this.musicName = str2;
        this.musicAuthorName = str3;
        this.coverUrlModel = urlModel;
        this.localExt = map;
    }
}
