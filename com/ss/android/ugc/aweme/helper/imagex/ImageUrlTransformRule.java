package com.ss.android.ugc.aweme.helper.imagex;

import X.C1886760z5b;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class ImageUrlTransformRule implements Serializable {
    public static final C1886760z5b Companion = new Object() { // from class: X.0z5b
    };
    public static final long serialVersionUID = 1;

    @SerializedName("file_format_pattern")
    public String fileFormatPattern;

    @SerializedName("file_formats")
    public List<String> fileFormats;

    @SerializedName("pattern")
    public String pattern;

    @SerializedName("template_formats")
    public List<String> templateFormats;

    public final String getFileFormatPattern() {
        return this.fileFormatPattern;
    }

    public final List<String> getFileFormats() {
        return this.fileFormats;
    }

    public final String getPattern() {
        return this.pattern;
    }

    public final List<String> getTemplateFormats() {
        return this.templateFormats;
    }

    public final boolean couldTransformFileFormat() {
        List<String> list;
        String str = this.fileFormatPattern;
        if (str == null || StringsKt__StringsKt.isBlank(str) || (list = this.fileFormats) == null || list.isEmpty()) {
            return false;
        }
        return true;
    }

    public final boolean couldTransformTemplate() {
        List<String> list;
        String str = this.pattern;
        if (str == null || StringsKt__StringsKt.isBlank(str) || (list = this.templateFormats) == null || list.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void setFileFormatPattern(String str) {
        this.fileFormatPattern = str;
    }

    public final void setFileFormats(List<String> list) {
        this.fileFormats = list;
    }

    public final void setPattern(String str) {
        this.pattern = str;
    }

    public final void setTemplateFormats(List<String> list) {
        this.templateFormats = list;
    }
}
