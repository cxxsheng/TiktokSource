package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextFormat;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.SchemaInfo;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class Text extends FlexModelBase<IText> implements IText {

    @SerializedName("default_format")
    public ITextFormat defaultFormat;

    @SerializedName("default_pattern")
    public String defaultPattern;

    @SerializedName("key")
    public String key;

    @SerializedName("pieces")
    public List<TextPiece> pieces;

    @SerializedName("schema_infos")
    public Map<String, SchemaInfo> schemaInfos;

    @Override // com.bytedance.android.live.base.model.message.IText
    public ITextFormat getDefaultFormat() {
        return this.defaultFormat;
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public String getKey() {
        return this.key;
    }

    public List<TextPiece> getMPieces() {
        return this.pieces;
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public Map<String, SchemaInfo> getSchemaInfos() {
        return this.schemaInfos;
    }

    public Text() {
        super(IText.class);
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public String getDefaultPattern() {
        String str = this.defaultPattern;
        if (str != null) {
            return str;
        }
        return "";
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public List<ITextPiece> getPieces() {
        return KotlinTypeUtilsKt.LIZ(this.pieces);
    }

    public String getDefaultColor() {
        ITextFormat iTextFormat = this.defaultFormat;
        if (iTextFormat != null) {
            return iTextFormat.getColor();
        }
        return null;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Text{key='");
        sb.append(this.key);
        sb.append('\'');
        sb.append(", defaultPattern='");
        sb.append(this.defaultPattern);
        sb.append('\'');
        sb.append(", defaultFormat=");
        sb.append(this.defaultFormat);
        sb.append(", pieces=");
        sb.append(this.pieces);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public void setDefaultFormat(ITextFormat iTextFormat) {
        this.defaultFormat = iTextFormat;
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public void setDefaultPattern(String str) {
        this.defaultPattern = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public void setKey(String str) {
        this.key = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IText
    public void setPieces(List<? extends ITextPiece> list) {
        this.pieces = KotlinTypeUtilsKt.LIZ(list);
    }
}
