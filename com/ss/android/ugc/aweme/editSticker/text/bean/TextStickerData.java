package com.ss.android.ugc.aweme.editSticker.text.bean;

import X.C0T36;
import X.C1371380lgL;
import X.InterfaceC726530SVc;
import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.editSticker.text.bean.InnerEffectTextLayoutConfig;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerCoverExtraData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerTextWrap;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextStickerData implements Parcelable, Cloneable, InterfaceC726530SVc {
    public static final Parcelable.Creator<TextStickerData> CREATOR = new Parcelable.Creator<TextStickerData>() { // from class: X.0SkE
        @Override // android.os.Parcelable.Creator
        public final TextStickerData[] newArray(int i) {
            return new TextStickerData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextStickerData createFromParcel(Parcel parcel) {
            boolean z;
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            InnerEffectTextLayoutConfig innerEffectTextLayoutConfigCreateFromParcel;
            boolean z6;
            boolean z7;
            boolean z8;
            boolean z9;
            boolean z10;
            boolean z11;
            boolean z12;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            int i3 = parcel.readInt();
            String string2 = parcel.readString();
            Point point = (Point) parcel.readParcelable(TextStickerData.class.getClassLoader());
            int i4 = parcel.readInt();
            int i5 = parcel.readInt();
            int i6 = parcel.readInt();
            int i7 = parcel.readInt();
            float f = parcel.readFloat();
            float f2 = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            float f3 = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            float f4 = parcel.readFloat();
            float f5 = parcel.readFloat();
            if (parcel.readInt() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (parcel.readInt() != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i8 = parcel.readInt();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i9 = parcel.readInt();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string6 = parcel.readString();
            if (parcel.readInt() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            int i10 = parcel.readInt();
            String[] strArrCreateStringArray = parcel.createStringArray();
            TextStickerTextWrap textStickerTextWrapCreateFromParcel = TextStickerTextWrap.CREATOR.createFromParcel(parcel);
            int i11 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i11);
            for (int i12 = 0; i12 != i11; i12++) {
                arrayList.add(TextStickerTextWrap.CREATOR.createFromParcel(parcel));
            }
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                innerEffectTextLayoutConfigCreateFromParcel = null;
            } else {
                innerEffectTextLayoutConfigCreateFromParcel = InnerEffectTextLayoutConfig.CREATOR.createFromParcel(parcel);
            }
            InnerEffectTextLayoutConfig innerEffectTextLayoutConfig = innerEffectTextLayoutConfigCreateFromParcel;
            TextStickerCoverExtraData textStickerCoverExtraDataCreateFromParcel = TextStickerCoverExtraData.CREATOR.createFromParcel(parcel);
            if (parcel.readInt() != 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            String string7 = parcel.readString();
            String string8 = parcel.readString();
            int i13 = parcel.readInt();
            if (parcel.readInt() != 0) {
                int i14 = parcel.readInt();
                arrayList2 = new ArrayList(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    arrayList2.add(parcel.readParcelable(TextStickerData.class.getClassLoader()));
                }
            }
            if (parcel.readInt() != 0) {
                z7 = true;
            } else {
                z7 = false;
            }
            if (parcel.readInt() != 0) {
                z8 = true;
            } else {
                z8 = false;
            }
            if (parcel.readInt() != 0) {
                z9 = true;
            } else {
                z9 = false;
            }
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            float f6 = parcel.readFloat();
            String string9 = parcel.readString();
            int i16 = parcel.readInt();
            int i17 = parcel.readInt();
            ArrayList<String> arrayListCreateStringArrayList2 = parcel.createStringArrayList();
            String string10 = parcel.readString();
            float f7 = parcel.readFloat();
            float f8 = parcel.readFloat();
            String string11 = parcel.readString();
            if (parcel.readInt() != 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            return new TextStickerData(string, i, i2, i3, string2, point, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, string3, string4, i9, string5, arrayListCreateStringArrayList, string6, z5, i10, strArrCreateStringArray, textStickerTextWrapCreateFromParcel, arrayList, innerEffectTextLayoutConfig, textStickerCoverExtraDataCreateFromParcel, z6, string7, string8, i13, arrayList2, z7, z8, z9, z10, z11, f6, string9, i16, i17, arrayListCreateStringArrayList2, string10, f7, f8, string11, z12, parcel.readInt());
        }
    };

    @SerializedName("ai_generated_text_cnt")
    public int aiGeneratedTextCnt;

    @SerializedName("align")
    public int align;

    @SerializedName("alpha")
    public float alpha;

    @SerializedName("audio_path_list")
    public List<String> audioPathList;

    @SerializedName("old_text")
    public String audioText;

    @SerializedName("audio_track_duration")
    public int audioTrackDuration;

    @SerializedName("audio_track_file_path")
    public String audioTrackFilePath;

    @SerializedName("audio_track_index")
    public int audioTrackIndex;
    public boolean autoSelect;

    @SerializedName("bg_mode")
    public int bgMode;

    @SerializedName("canUseUnderLine")
    public boolean canUseUnderLine;

    @SerializedName("click_action")
    public int clickAction;

    @SerializedName("color")
    public int color;

    @SerializedName("cover_extra_data")
    public TextStickerCoverExtraData coverExtraData;

    @SerializedName("is_disallow_delete")
    public boolean deletable;

    @SerializedName("edit_center_point")
    public Point editCenterPoint;

    @SerializedName("effect_text_layout_config")
    public InnerEffectTextLayoutConfig effectTextLayoutConfig;

    @SerializedName("mEndTime")
    public int endTime;

    @SerializedName("font_id")
    public String fontId;

    @SerializedName("font_path")
    public String fontPath;
    public int fontSize;

    @SerializedName("font_type")
    public String fontType;

    @SerializedName("has_read_text_audio")
    public boolean hasReadTextAudio;

    @SerializedName("is_ai_generated_text")
    public int isAIGeneratedText;
    public boolean isAutoAdd;
    public boolean isCreateTimeSticker;

    @SerializedName("is_disallow_all_interaction")
    public boolean isDisallowAllInteraction;

    @SerializedName("is_disallow_edit")
    public boolean isDisallowEdit;

    @SerializedName("isLeftAxis")
    public boolean isLeftAxis;

    @SerializedName("is_place_holder")
    public boolean isPlaceholder;

    @SerializedName("is_self_tone")
    public boolean isSelfTone;

    @SerializedName("maxTBPadding")
    public float maxTBPadding;

    @SerializedName("max_width")
    public int maxWidth;

    @SerializedName("nle_uuid")
    public String nleUuid;

    @SerializedName("normalized_center_x")
    public float normalizedCenterX;

    @SerializedName("normalized_center_y")
    public float normalizedCenterY;

    @SerializedName("r")
    public float rotation;

    @SerializedName("s")
    public float scale;

    @SerializedName("selected_tab_name")
    public String selectTabName;

    @SerializedName("speaker_id")
    public String speakerID;

    @SerializedName("mStartTime")
    public int startTime;

    @SerializedName("sticker_nle_uuid")
    public String stickerNleUuid;
    public List<? extends TextExtraStruct> textExtraList;
    public int textLabelDrawableResId;
    public int textLabelHeightInPx;

    @SerializedName("text_str")
    public String textStr;

    @SerializedName("text_str_ary")
    public String[] textStrAry;

    @SerializedName("text_str_wrap")
    public TextStickerTextWrap textWrap;

    @SerializedName("text_str_wrap_list")
    public List<TextStickerTextWrap> textWrapList;

    @SerializedName("tts_challenges")
    public List<String> ttsChallenges;

    @SerializedName("mUIEndTime")
    public int uiEndTime;

    @SerializedName("mUIStartTime")
    public int uiStartTime;

    @SerializedName("use_default_font_backup")
    public boolean useDefaultFontBackup;
    public boolean useVERender;

    @SerializedName("voice_effect_id")
    public String voiceEffectId;
    public float x;
    public float y;

    public TextStickerData() {
        this(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
    }

    public TextStickerData(String str) {
        this(str, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -2, 4194303, null);
    }

    public TextStickerData(String str, int i) {
        this(str, i, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -4, 4194303, null);
    }

    public TextStickerData(String str, int i, int i2) {
        this(str, i, i2, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -8, 4194303, null);
    }

    public TextStickerData(String str, int i, int i2, int i3) {
        this(str, i, i2, i3, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -16, 4194303, null);
    }

    public TextStickerData(String str, int i, int i2, int i3, String str2) {
        this(str, i, i2, i3, str2, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -32, 4194303, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint) {
        this(str, i, i2, i3, str2, editCenterPoint, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -64, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -128, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -256, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -512, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1024, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -2048, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -4096, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -8192, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -16384, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -32768, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -65536, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -131072, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -262144, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -524288, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1048576, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -2097152, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -4194304, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -8388608, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, ViewCompat.MEASURED_STATE_MASK, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -33554432, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -67108864, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -134217728, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -268435456, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -536870912, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1073741824, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, Integer.MIN_VALUE, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194303, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194302, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194300, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194296, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194288, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194272, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194240, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194176, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4194048, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4193792, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4193280, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4192256, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4190208, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4186112, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, 0, null, null, 0.0f, 0.0f, null, false, 0, 0, 4177920, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, i13, null, null, 0.0f, 0.0f, null, false, 0, 0, 4161536, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13, List<String> list2) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, i13, list2, null, 0.0f, 0.0f, null, false, 0, 0, 4128768, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13, List<String> list2, String selectTabName) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, i13, list2, selectTabName, 0.0f, 0.0f, null, false, 0, 0, 4063232, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13, List<String> list2, String selectTabName, float f7) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, i13, list2, selectTabName, f7, 0.0f, null, false, 0, 0, 3932160, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13, List<String> list2, String selectTabName, float f7, float f8) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, i13, list2, selectTabName, f7, f8, null, false, 0, 0, 3670016, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13, List<String> list2, String selectTabName, float f7, float f8, String str9) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, i13, list2, selectTabName, f7, f8, str9, false, 0, 0, 3145728, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13, List<String> list2, String selectTabName, float f7, float f8, String str9, boolean z12) {
        this(str, i, i2, i3, str2, editCenterPoint, i4, i5, i6, i7, f, f2, z, f3, z2, f4, f5, z3, z4, i8, nleUuid, str3, i9, str4, audioPathList, str5, z5, i10, textStrAry, textWrap, textWrapList, innerEffectTextLayoutConfig, coverExtraData, z6, str6, str7, i11, list, z7, z8, z9, z10, z11, f6, str8, i12, i13, list2, selectTabName, f7, f8, str9, z12, 0, 0, 2097152, null);
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
    }

    @Deprecated(message = "")
    public static /* synthetic */ void getTextStrAry$annotations() {
    }

    @Deprecated(message = "")
    public static /* synthetic */ void getTextWrap$annotations() {
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.textStr);
        dest.writeInt(this.bgMode);
        dest.writeInt(this.color);
        dest.writeInt(this.align);
        dest.writeString(this.fontType);
        dest.writeParcelable(this.editCenterPoint, i);
        dest.writeInt(this.startTime);
        dest.writeInt(this.endTime);
        dest.writeInt(this.uiStartTime);
        dest.writeInt(this.uiEndTime);
        dest.writeFloat(this.x);
        dest.writeFloat(this.y);
        dest.writeInt(this.isLeftAxis ? 1 : 0);
        dest.writeFloat(this.maxTBPadding);
        dest.writeInt(this.canUseUnderLine ? 1 : 0);
        dest.writeFloat(this.rotation);
        dest.writeFloat(this.scale);
        dest.writeInt(this.autoSelect ? 1 : 0);
        dest.writeInt(this.hasReadTextAudio ? 1 : 0);
        dest.writeInt(this.audioTrackIndex);
        dest.writeString(this.nleUuid);
        dest.writeString(this.audioTrackFilePath);
        dest.writeInt(this.audioTrackDuration);
        dest.writeString(this.audioText);
        dest.writeStringList(this.audioPathList);
        dest.writeString(this.speakerID);
        dest.writeInt(this.isSelfTone ? 1 : 0);
        dest.writeInt(this.fontSize);
        dest.writeStringArray(this.textStrAry);
        this.textWrap.writeToParcel(dest, i);
        List<TextStickerTextWrap> list = this.textWrapList;
        dest.writeInt(list.size());
        Iterator<TextStickerTextWrap> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, i);
        }
        InnerEffectTextLayoutConfig innerEffectTextLayoutConfig = this.effectTextLayoutConfig;
        if (innerEffectTextLayoutConfig == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            innerEffectTextLayoutConfig.writeToParcel(dest, i);
        }
        this.coverExtraData.writeToParcel(dest, i);
        dest.writeInt(this.isCreateTimeSticker ? 1 : 0);
        dest.writeString(this.fontId);
        dest.writeString(this.fontPath);
        dest.writeInt(this.maxWidth);
        List<? extends TextExtraStruct> list2 = this.textExtraList;
        if (list2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list2.size());
            Iterator<? extends TextExtraStruct> it2 = list2.iterator();
            while (it2.hasNext()) {
                dest.writeParcelable(it2.next(), i);
            }
        }
        dest.writeInt(this.isAutoAdd ? 1 : 0);
        dest.writeInt(this.useDefaultFontBackup ? 1 : 0);
        dest.writeInt(this.isDisallowEdit ? 1 : 0);
        dest.writeInt(this.deletable ? 1 : 0);
        dest.writeInt(this.isDisallowAllInteraction ? 1 : 0);
        dest.writeFloat(this.alpha);
        dest.writeString(this.voiceEffectId);
        dest.writeInt(this.isAIGeneratedText);
        dest.writeInt(this.aiGeneratedTextCnt);
        dest.writeStringList(this.ttsChallenges);
        dest.writeString(this.selectTabName);
        dest.writeFloat(this.normalizedCenterX);
        dest.writeFloat(this.normalizedCenterY);
        dest.writeString(this.stickerNleUuid);
        dest.writeInt(this.isPlaceholder ? 1 : 0);
        dest.writeInt(this.clickAction);
    }

    public final int getAiGeneratedTextCnt() {
        return this.aiGeneratedTextCnt;
    }

    public final int getAlign() {
        return this.align;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final List<String> getAudioPathList() {
        return this.audioPathList;
    }

    public final String getAudioText() {
        return this.audioText;
    }

    public final int getAudioTrackDuration() {
        return this.audioTrackDuration;
    }

    public final String getAudioTrackFilePath() {
        return this.audioTrackFilePath;
    }

    public final int getAudioTrackIndex() {
        return this.audioTrackIndex;
    }

    public final boolean getAutoSelect() {
        return this.autoSelect;
    }

    public final int getBgMode() {
        return this.bgMode;
    }

    public final boolean getCanUseUnderLine() {
        return this.canUseUnderLine;
    }

    public final int getClickAction() {
        return this.clickAction;
    }

    public final int getColor() {
        return this.color;
    }

    public final TextStickerCoverExtraData getCoverExtraData() {
        return this.coverExtraData;
    }

    public final boolean getDeletable() {
        return this.deletable;
    }

    public final Point getEditCenterPoint() {
        return this.editCenterPoint;
    }

    public final InnerEffectTextLayoutConfig getEffectTextLayoutConfig() {
        return this.effectTextLayoutConfig;
    }

    public final int getEndTime() {
        return this.endTime;
    }

    public final String getFontId() {
        return this.fontId;
    }

    public final String getFontPath() {
        return this.fontPath;
    }

    public final int getFontSize() {
        return this.fontSize;
    }

    public final String getFontType() {
        return this.fontType;
    }

    public final boolean getHasReadTextAudio() {
        return this.hasReadTextAudio;
    }

    public final float getMaxTBPadding() {
        return this.maxTBPadding;
    }

    public final int getMaxWidth() {
        return this.maxWidth;
    }

    public final String getNleUuid() {
        return this.nleUuid;
    }

    public final float getNormalizedCenterX() {
        return this.normalizedCenterX;
    }

    public final float getNormalizedCenterY() {
        return this.normalizedCenterY;
    }

    public final float getRotation() {
        return this.rotation;
    }

    public final float getScale() {
        return this.scale;
    }

    public final String getSelectTabName() {
        return this.selectTabName;
    }

    public final String getSpeakerID() {
        return this.speakerID;
    }

    public final int getStartTime() {
        return this.startTime;
    }

    public final String getStickerNleUuid() {
        return this.stickerNleUuid;
    }

    public final List<TextExtraStruct> getTextExtraList() {
        return this.textExtraList;
    }

    public final int getTextLabelDrawableResId() {
        return this.textLabelDrawableResId;
    }

    public final int getTextLabelHeightInPx() {
        return this.textLabelHeightInPx;
    }

    public final String getTextStr() {
        return this.textStr;
    }

    public final List<TextStickerTextWrap> getTextWrapList() {
        return this.textWrapList;
    }

    public final List<String> getTtsChallenges() {
        return this.ttsChallenges;
    }

    public final int getUiEndTime() {
        return this.uiEndTime;
    }

    public final int getUiStartTime() {
        return this.uiStartTime;
    }

    public final boolean getUseDefaultFontBackup() {
        return this.useDefaultFontBackup;
    }

    public final boolean getUseVERender() {
        return this.useVERender;
    }

    public final String getVoiceEffectId() {
        return this.voiceEffectId;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int isAIGeneratedText() {
        return this.isAIGeneratedText;
    }

    public final boolean isAutoAdd() {
        return this.isAutoAdd;
    }

    public final boolean isCreateTimeSticker() {
        return this.isCreateTimeSticker;
    }

    public final boolean isDisallowAllInteraction() {
        return this.isDisallowAllInteraction;
    }

    public final boolean isDisallowEdit() {
        return this.isDisallowEdit;
    }

    public final boolean isLeftAxis() {
        return this.isLeftAxis;
    }

    public final boolean isPlaceholder() {
        return this.isPlaceholder;
    }

    public final boolean isSelfTone() {
        return this.isSelfTone;
    }

    public TextStickerData(String str, int i, int i2, int i3, String str2, Point editCenterPoint, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String nleUuid, String str3, int i9, String str4, List<String> audioPathList, String str5, boolean z5, int i10, String[] textStrAry, TextStickerTextWrap textWrap, List<TextStickerTextWrap> textWrapList, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData coverExtraData, boolean z6, String str6, String str7, int i11, List<? extends TextExtraStruct> list, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str8, int i12, int i13, List<String> list2, String selectTabName, float f7, float f8, String str9, boolean z12, int i14) {
        Intrinsics.checkNotNullParameter(editCenterPoint, "editCenterPoint");
        Intrinsics.checkNotNullParameter(nleUuid, "nleUuid");
        Intrinsics.checkNotNullParameter(audioPathList, "audioPathList");
        Intrinsics.checkNotNullParameter(textStrAry, "textStrAry");
        Intrinsics.checkNotNullParameter(textWrap, "textWrap");
        Intrinsics.checkNotNullParameter(textWrapList, "textWrapList");
        Intrinsics.checkNotNullParameter(coverExtraData, "coverExtraData");
        Intrinsics.checkNotNullParameter(selectTabName, "selectTabName");
        this.textStr = str;
        this.bgMode = i;
        this.color = i2;
        this.align = i3;
        this.fontType = str2;
        this.editCenterPoint = editCenterPoint;
        this.startTime = i4;
        this.endTime = i5;
        this.uiStartTime = i6;
        this.uiEndTime = i7;
        this.x = f;
        this.y = f2;
        this.isLeftAxis = z;
        this.maxTBPadding = f3;
        this.canUseUnderLine = z2;
        this.rotation = f4;
        this.scale = f5;
        this.autoSelect = z3;
        this.hasReadTextAudio = z4;
        this.audioTrackIndex = i8;
        this.nleUuid = nleUuid;
        this.audioTrackFilePath = str3;
        this.audioTrackDuration = i9;
        this.audioText = str4;
        this.audioPathList = audioPathList;
        this.speakerID = str5;
        this.isSelfTone = z5;
        this.fontSize = i10;
        this.textStrAry = textStrAry;
        this.textWrap = textWrap;
        this.textWrapList = textWrapList;
        this.effectTextLayoutConfig = innerEffectTextLayoutConfig;
        this.coverExtraData = coverExtraData;
        this.isCreateTimeSticker = z6;
        this.fontId = str6;
        this.fontPath = str7;
        this.maxWidth = i11;
        this.textExtraList = list;
        this.isAutoAdd = z7;
        this.useDefaultFontBackup = z8;
        this.isDisallowEdit = z9;
        this.deletable = z10;
        this.isDisallowAllInteraction = z11;
        this.alpha = f6;
        this.voiceEffectId = str8;
        this.isAIGeneratedText = i12;
        this.aiGeneratedTextCnt = i13;
        this.ttsChallenges = list2;
        this.selectTabName = selectTabName;
        this.normalizedCenterX = f7;
        this.normalizedCenterY = f8;
        this.stickerNleUuid = str9;
        this.isPlaceholder = z12;
        this.clickAction = i14;
        this.textLabelDrawableResId = -1;
        this.textLabelHeightInPx = -1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r50v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r50v3 */
    /* JADX WARN: Type inference failed for: r50v5 */
    public TextStickerData(String str, int i, int i2, int i3, String str2, Point point, int i4, int i5, int i6, int i7, float f, float f2, boolean z, float f3, boolean z2, float f4, float f5, boolean z3, boolean z4, int i8, String str3, String str4, int i9, String str5, List list, String str6, boolean z5, int i10, String[] strArr, TextStickerTextWrap textStickerTextWrap, List list2, InnerEffectTextLayoutConfig innerEffectTextLayoutConfig, TextStickerCoverExtraData textStickerCoverExtraData, boolean z6, String str7, String str8, int i11, List list3, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, float f6, String str9, int i12, int i13, List list4, String str10, float f7, float f8, String str11, boolean z12, int i14, int i15, int i16, DefaultConstructorMarker defaultConstructorMarker) {
        String str12;
        boolean z13 = z12;
        String str13 = str11;
        float f9 = f8;
        float f10 = f7;
        String str14 = str10;
        List list5 = list4;
        int i17 = i13;
        int i18 = i3;
        int i19 = i12;
        boolean z14 = z2;
        boolean z15 = z10;
        TextStickerTextWrap textStickerTextWrap2 = textStickerTextWrap;
        boolean z16 = z9;
        boolean z17 = z7;
        String[] strArr2 = strArr;
        int i20 = i11;
        String str15 = str7;
        TextStickerCoverExtraData textStickerCoverExtraData2 = textStickerCoverExtraData;
        List listArrayListOf = list2;
        boolean z18 = z8;
        int i21 = i10;
        boolean z19 = z5;
        String str16 = str6;
        List arrayList = list;
        String str17 = str5;
        int i22 = i9;
        InnerEffectTextLayoutConfig innerEffectTextLayoutConfig2 = innerEffectTextLayoutConfig;
        String str18 = str4;
        String str19 = str3;
        boolean z20 = z4;
        boolean z21 = z3;
        float f11 = f5;
        int i23 = i8;
        float f12 = f4;
        float f13 = f3;
        String str20 = str8;
        boolean z22 = z;
        boolean z23 = z6;
        float f14 = f2;
        int i24 = i5;
        int i25 = i7;
        int i26 = i6;
        String str21 = str9;
        int i27 = i4;
        Point point2 = point;
        String str22 = str2;
        float f15 = f6;
        int i28 = i2;
        float f16 = f;
        int i29 = i;
        boolean z24 = z11;
        String str23 = (i15 & 1) != 0 ? null : str;
        i29 = (i15 & 2) != 0 ? 0 : i29;
        i28 = (i15 & 4) != 0 ? 0 : i28;
        i18 = (i15 & 8) != 0 ? 0 : i18;
        str22 = (i15 & 16) != 0 ? null : str22;
        point2 = (i15 & 32) != 0 ? new Point() : point2;
        i27 = (i15 & 64) != 0 ? 0 : i27;
        i24 = (i15 & 128) != 0 ? 0 : i24;
        i26 = (i15 & 256) != 0 ? 0 : i26;
        i25 = (i15 & 512) != 0 ? 0 : i25;
        f16 = (i15 & 1024) != 0 ? 0.0f : f16;
        f14 = (i15 & 2048) != 0 ? 0.0f : f14;
        z22 = (i15 & 4096) != 0 ? false : z22;
        f13 = (i15 & 8192) != 0 ? -1.0f : f13;
        z14 = (i15 & 16384) != 0 ? true : z14;
        f12 = (i15 & 32768) != 0 ? 0.0f : f12;
        f11 = (i15 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? 0.0f : f11;
        z21 = (i15 & 131072) != 0 ? false : z21;
        z20 = (262144 & i15) != 0 ? false : z20;
        i23 = (524288 & i15) != 0 ? -1 : i23;
        str19 = (1048576 & i15) != 0 ? "" : str19;
        str18 = (2097152 & i15) != 0 ? null : str18;
        i22 = (4194304 & i15) != 0 ? 0 : i22;
        str17 = (8388608 & i15) != 0 ? null : str17;
        arrayList = (16777216 & i15) != 0 ? new ArrayList() : arrayList;
        str16 = (33554432 & i15) != 0 ? null : str16;
        z19 = (67108864 & i15) != 0 ? false : z19;
        i21 = (134217728 & i15) != 0 ? 28 : i21;
        strArr2 = (268435456 & i15) != 0 ? new String[0] : strArr2;
        if ((536870912 & i15) != 0) {
            if (strArr2 == null || strArr2.length == 0) {
                HashMap map = new HashMap();
                Pair pair = new Pair("", new ArrayList());
                textStickerTextWrap2 = new TextStickerTextWrap(map, pair, ((String) pair.getFirst()).length(), false, false);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StringBuilder sb = new StringBuilder();
                for (String str24 : strArr2) {
                    sb.append(str24);
                    linkedHashMap.put(new TextStickerString(str24), new ArrayList());
                }
                Pair pair2 = new Pair(sb.toString(), new ArrayList());
                textStickerTextWrap2 = new TextStickerTextWrap(linkedHashMap, pair2, ((String) pair2.getFirst()).length(), false, false);
            }
        }
        listArrayListOf = (1073741824 & i15) != 0 ? CollectionsKt__CollectionsKt.arrayListOf(textStickerTextWrap2) : listArrayListOf;
        innerEffectTextLayoutConfig2 = (i15 & Integer.MIN_VALUE) != 0 ? null : innerEffectTextLayoutConfig2;
        if ((i16 & 1) != 0) {
            str12 = null;
            textStickerCoverExtraData2 = new TextStickerCoverExtraData(true);
        } else {
            str12 = null;
        }
        this(str23, i29, i28, i18, str22, point2, i27, i24, i26, i25, f16, f14, z22, f13, z14, f12, f11, z21, z20, i23, str19, str18, i22, str17, arrayList, str16, z19, i21, strArr2, textStickerTextWrap2, listArrayListOf, innerEffectTextLayoutConfig2, textStickerCoverExtraData2, (i16 & 2) != 0 ? false : z23, (i16 & 4) != 0 ? str12 : str15, (i16 & 8) != 0 ? str12 : str20, (i16 & 16) != 0 ? -1 : i20, (i16 & 32) == 0 ? list3 : str12, (i16 & 64) != 0 ? false : z17, (i16 & 128) != 0 ? false : z18, (i16 & 256) != 0 ? false : z16, (i16 & 512) != 0 ? true : z15, (i16 & 1024) != 0 ? false : z24, (i16 & 2048) != 0 ? 1.0f : f15, (i16 & 4096) != 0 ? null : str21, (i16 & 8192) != 0 ? 0 : i19, (i16 & 16384) != 0 ? 0 : i17, (i16 & 32768) != 0 ? new ArrayList() : list5, (i16 & LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != 0 ? "" : str14, (i16 & 131072) != 0 ? 0.5f : f10, (262144 & i16) != 0 ? 0.5f : f9, (524288 & i16) != 0 ? null : str13, (1048576 & i16) != 0 ? false : z13, (i16 & 2097152) == 0 ? i14 : -1);
    }

    public final boolean hasTimeData() {
        if (this.endTime != 0) {
            return true;
        }
        return false;
    }

    public final TextStickerEditText.FillMode getBgFillMode() {
        TextStickerEditText.FillMode fillMode = TextStickerEditText.FillMode.getFillMode(this.bgMode);
        Intrinsics.checkNotNullExpressionValue(fillMode, "getFillMode(...)");
        return fillMode;
    }

    public final boolean hasPositionData() {
        boolean z;
        if (this.scale == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        return !z;
    }

    public final void clearAudioTrack() {
        this.hasReadTextAudio = false;
        this.audioTrackIndex = -1;
        this.nleUuid = "";
        this.audioTrackDuration = 0;
        this.audioTrackFilePath = null;
        this.audioText = "";
        this.speakerID = null;
        this.voiceEffectId = null;
        this.ttsChallenges = null;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextStickerData m826clone() throws CloneNotSupportedException {
        try {
            Object objClone = super.clone();
            Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData");
            return (TextStickerData) objClone;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.be.tex43", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new TextStickerData(null, 0, 0, 0, null, null, 0, 0, 0, 0, 0.0f, 0.0f, false, 0.0f, false, 0.0f, 0.0f, false, false, 0, null, null, 0, null, null, null, false, 0, null, null, null, null, null, false, null, null, 0, null, false, false, false, false, false, 0.0f, null, 0, 0, null, null, 0.0f, 0.0f, null, false, 0, -1, 4194303, null);
        }
    }

    public final void setAIGeneratedText(int i) {
        this.isAIGeneratedText = i;
    }

    public final void setAiGeneratedTextCnt(int i) {
        this.aiGeneratedTextCnt = i;
    }

    public final void setAlign(int i) {
        this.align = i;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setAudioText(String str) {
        this.audioText = str;
    }

    public final void setAudioTrackDuration(int i) {
        this.audioTrackDuration = i;
    }

    public final void setAudioTrackFilePath(String str) {
        this.audioTrackFilePath = str;
    }

    public final void setAudioTrackIndex(int i) {
        this.audioTrackIndex = i;
    }

    public final void setAutoAdd(boolean z) {
        this.isAutoAdd = z;
    }

    public final void setAutoSelect(boolean z) {
        this.autoSelect = z;
    }

    public final void setBgMode(int i) {
        this.bgMode = i;
    }

    public final void setCanUseUnderLine(boolean z) {
        this.canUseUnderLine = z;
    }

    public final void setClickAction(int i) {
        this.clickAction = i;
    }

    public final void setColor(int i) {
        this.color = i;
    }

    public final void setCreateTimeSticker(boolean z) {
        this.isCreateTimeSticker = z;
    }

    public final void setDeletable(boolean z) {
        this.deletable = z;
    }

    public final void setDisallowAllInteraction(boolean z) {
        this.isDisallowAllInteraction = z;
    }

    public final void setDisallowEdit(boolean z) {
        this.isDisallowEdit = z;
    }

    public final void setEffectTextLayoutConfig(InnerEffectTextLayoutConfig innerEffectTextLayoutConfig) {
        this.effectTextLayoutConfig = innerEffectTextLayoutConfig;
    }

    public final void setEndTime(int i) {
        this.endTime = i;
    }

    public final void setFontId(String str) {
        this.fontId = str;
    }

    public final void setFontPath(String str) {
        this.fontPath = str;
    }

    public final void setFontSize(int i) {
        this.fontSize = i;
    }

    public final void setFontType(String str) {
        this.fontType = str;
    }

    public final void setHasReadTextAudio(boolean z) {
        this.hasReadTextAudio = z;
    }

    public final void setLeftAxis(boolean z) {
        this.isLeftAxis = z;
    }

    public final void setMaxTBPadding(float f) {
        this.maxTBPadding = f;
    }

    public final void setMaxWidth(int i) {
        this.maxWidth = i;
    }

    public final void setNormalizedCenterX(float f) {
        this.normalizedCenterX = f;
    }

    public final void setNormalizedCenterY(float f) {
        this.normalizedCenterY = f;
    }

    public final void setPlaceholder(boolean z) {
        this.isPlaceholder = z;
    }

    public final void setRotation(float f) {
        this.rotation = f;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setSelfTone(boolean z) {
        this.isSelfTone = z;
    }

    public final void setSpeakerID(String str) {
        this.speakerID = str;
    }

    public final void setStartTime(int i) {
        this.startTime = i;
    }

    public final void setStickerNleUuid(String str) {
        this.stickerNleUuid = str;
    }

    public final void setTextExtraList(List<? extends TextExtraStruct> list) {
        this.textExtraList = list;
    }

    public final void setTextLabelDrawableResId(int i) {
        this.textLabelDrawableResId = i;
    }

    public final void setTextLabelHeightInPx(int i) {
        this.textLabelHeightInPx = i;
    }

    public final void setTextStr(String str) {
        this.textStr = str;
    }

    public final void setTtsChallenges(List<String> list) {
        this.ttsChallenges = list;
    }

    public final void setUiEndTime(int i) {
        this.uiEndTime = i;
    }

    public final void setUiStartTime(int i) {
        this.uiStartTime = i;
    }

    public final void setUseDefaultFontBackup(boolean z) {
        this.useDefaultFontBackup = z;
    }

    public final void setUseVERender(boolean z) {
        this.useVERender = z;
    }

    public final void setVoiceEffectId(String str) {
        this.voiceEffectId = str;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public final void setAudioPathList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.audioPathList = list;
    }

    public final void setCoverExtraData(TextStickerCoverExtraData textStickerCoverExtraData) {
        Intrinsics.checkNotNullParameter(textStickerCoverExtraData, "<set-?>");
        this.coverExtraData = textStickerCoverExtraData;
    }

    public final void setEditCenterPoint(Point point) {
        Intrinsics.checkNotNullParameter(point, "<set-?>");
        this.editCenterPoint = point;
    }

    public final void setNleUuid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.nleUuid = str;
    }

    public final void setSelectTabName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.selectTabName = str;
    }

    public final void setTextWrapList(List<TextStickerTextWrap> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.textWrapList = list;
    }

    public final boolean isVisibleWhen(long j) {
        if (hasTimeData()) {
            int i = this.startTime;
            if (j > this.endTime + 1 || i > j) {
                return false;
            }
        }
        return true;
    }

    public final void setFontTypeWithIdAndPath(String str) {
        this.fontType = str;
        C0T36.LJIIIIZZ().getClass();
        C1371380lgL c1371380lgLLJ = C0T36.LJ(str);
        if (c1371380lgLLJ != null) {
            this.fontId = c1371380lgLLJ.LJIILIIL.getEffectId();
            this.fontPath = c1371380lgLLJ.LJIILIIL.getUnzipPath();
        } else {
            this.fontId = "";
            this.fontPath = "";
        }
    }
}
