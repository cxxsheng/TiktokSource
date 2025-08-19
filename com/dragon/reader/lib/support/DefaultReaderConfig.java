package com.dragon.reader.lib.support;

import X.C2214001BeF;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.annotation.TextType;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.parserlevel.model.line.IDragonParagraph;
import com.dragon.reader.lib.support.vertical.VerticalConfig;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.text.DateFormat;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class DefaultReaderConfig implements IReaderConfig {
    public int a;
    public final Context appContext;
    public int b;
    public int c;
    public ReaderClient client;
    public int d;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final SharedPreferences preferences;
    public HashMap<IDragonParagraph.Type, Typeface> typefaceMap = new HashMap<>();
    public int e = -1;
    public long f = -1;
    public final VerticalConfig g = new VerticalConfig();

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean enableFloatElement() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getFontPxToEmScale() {
        return 23;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getMemoryCacheMaxCount() {
        return 5;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final float getPageBackgroundClipThreshold() {
        return 0.4f;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public boolean isDebug() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean isEnableDrawingOptV29() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean isEnableMarkCoordinates() {
        return true;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public boolean isFakeBold(IDragonParagraph.Type type) {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean isSingleChapterMode() {
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        this.client = null;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getBottomSpaceHeight() {
        return this.a;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getConcaveHeight() {
        return this.b;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getLineSpacingMode() {
        return this.c;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getMarginBottom() {
        return this.i;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getMarginLeft() {
        return this.j;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getMarginRight() {
        return this.k;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getMarginTop() {
        return this.h;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getPageTurnMode() {
        return this.d;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final VerticalConfig getVerticalConfig() {
        return this.g;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getAutoPageSpeedGear() {
        return this.preferences.getInt("reader_lib_key_auto_page_speed_gear", 3);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final Drawable getBackground() {
        return new ColorDrawable(getBackgroundColor());
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getBrightnessProgress() {
        int i = this.e;
        if (i >= 0) {
            return i;
        }
        LJI();
        return this.e;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getDayTheme() {
        return this.preferences.getInt("reader_lib_reader_day_theme", 1);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getOriginalPageTurnMode() {
        return this.preferences.getInt("reader_lib_page_turn_mode", 0);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getParaPadding() {
        return ReaderUtils.dp2px(this.appContext, 10);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getParaTextSize() {
        return this.preferences.getInt("reader_lib_para_text_size", dp2px(23));
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getTheme() {
        return this.preferences.getInt("reader_lib_theme", 1);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getTitleTextSize() {
        return this.preferences.getInt("reader_lib_title_text_size", dp2px(28));
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean isAscending() {
        return this.preferences.getBoolean("reader_lib_key_is_ascend", true);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean isAutoPageMode() {
        if (this.d == 5) {
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean isBlackTheme() {
        if (getTheme() == 5) {
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public boolean isEyeProtectOpen() {
        return this.preferences.getBoolean("reader_lib_key_is_eye_protect_open", false);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public boolean isUpDownPageMode() {
        int i = this.d;
        if (i != 4 && i != 5) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean lastTimeIsUseTTEngine() {
        if (this.preferences.getInt("last_parse_engine", -1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public String getFontName() {
        if (getFontStyle(IDragonParagraph.Type.PARAGRAPH) == null) {
            return "";
        }
        return this.preferences.getString("reader_lib_font_name", "");
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean hasSetStandaloneBrightness() {
        if (this.f == -1 && this.preferences.getInt("key_screen_brightness", -1) == -1) {
            return false;
        }
        return true;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final boolean isUseStandaloneBrightness() {
        long j = this.f;
        if (j >= 0) {
            if (j != 0) {
                return true;
            }
            return false;
        }
        LJI();
        if (this.f > 0) {
            return true;
        }
        return false;
    }

    public final void LJI() {
        long j;
        try {
            j = this.preferences.getLong("key_screen_brightness", -1L);
        } catch (Exception unused) {
            j = this.preferences.getInt("key_screen_brightness", -1);
        }
        if (j < 0) {
            return;
        }
        this.e = (byte) j;
        this.f = (j >> 8) & 1;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getBackgroundColor() {
        Context context = this.appContext;
        int theme = getTheme();
        if (theme != 1) {
            if (theme != 2) {
                if (theme != 3) {
                    if (theme != 4) {
                        if (theme != 5) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061685);
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061678);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06167b);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061681);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f06168a);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061685);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getBaseTextColor() {
        int theme = getTheme();
        if (theme != 1) {
            if (theme != 2) {
                if (theme != 3) {
                    if (theme != 4) {
                        if (theme != 5) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061688);
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f06167a);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061631);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061638);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061642);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061688);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public int getLightTextColor() {
        int theme = getTheme();
        if (theme != 1) {
            if (theme != 2) {
                if (theme != 3) {
                    if (theme != 4) {
                        if (theme != 5) {
                            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061687);
                        }
                        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061679);
                    }
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f06167c);
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061682);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f06168b);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.appContext, R.color.__res_0x7f061687);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReaderConfig{pageTurnMode=");
        sb.append(this.d);
        sb.append(", theme=");
        sb.append(getTheme());
        sb.append(", textSize=");
        sb.append(getParaTextSize());
        sb.append(", fontName=");
        sb.append(getFontName());
        sb.append(", enableMarkCoordinates=");
        sb.append(false);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        this.client = readerClient;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setBottomSpaceHeight(int i) {
        this.a = i;
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setConcaveHeight(int i) {
        this.b = i;
    }

    public int dp2px(int i) {
        return ReaderUtils.dp2px(this.appContext, i);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final Typeface getFontStyle(IDragonParagraph.Type type) {
        return this.typefaceMap.get(type);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setAscending(boolean z) {
        this.preferences.edit().putBoolean("reader_lib_key_is_ascend", z).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setAutoPageSpeedGear(int i) {
        this.preferences.edit().putInt("reader_lib_key_auto_page_speed_gear", i).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setOriginalPageTurnMode(int i) {
        this.preferences.edit().putInt("reader_lib_page_turn_mode", i).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setUseTTEngine(boolean z) {
        this.preferences.edit().putInt("last_parse_engine", z ? 1 : 0).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final String getFontFilePath(IDragonParagraph.Type type) {
        SharedPreferences sharedPreferences = this.preferences;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reader_lib_key_font_style_");
        sb.append(type);
        return sharedPreferences.getString(StringBuilderCache.release(sb), "");
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getReaderType(String str) {
        SharedPreferences sharedPreferences = this.preferences;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reader_type");
        sb.append(str);
        return sharedPreferences.getInt(StringBuilderCache.release(sb), -1);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public void setParaTextSize(int i) {
        ReaderLog.op("更新正文字号为%d", Integer.valueOf(i));
        this.preferences.edit().putInt("reader_lib_para_text_size", i).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public void setTitleTextSize(int i) {
        ReaderLog.op("更新标题字号为%d", Integer.valueOf(i));
        this.preferences.edit().putInt("reader_lib_title_text_size", i).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setBrightnessProgress(int i) {
        if (this.f < 0) {
            LJI();
        }
        this.e = i;
        this.f = 1L;
        this.preferences.edit().putLong("key_screen_brightness", this.e | (this.f << 8)).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public void setEyeProtectOpen(boolean z) {
        boolean zIsEyeProtectOpen = isEyeProtectOpen();
        ReaderLog.op("当前护眼模式是: %s, 更新为: %s.", Boolean.valueOf(zIsEyeProtectOpen), Boolean.valueOf(z));
        if (zIsEyeProtectOpen != z) {
            this.preferences.edit().putBoolean("reader_lib_key_is_eye_protect_open", z).apply();
            ReaderClient readerClient = this.client;
            if (readerClient != null) {
                readerClient.getConfigObservable().onEyeProtectionChanged();
            }
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public void setLineSpacingMode(int i) {
        if (this.c != i) {
            this.c = i;
            this.preferences.edit().putInt("reader_lib_key_line_spacing_mode", i).apply();
            ReaderClient readerClient = this.client;
            if (readerClient != null) {
                readerClient.getConfigObservable().onLineSpaceChanged(i);
            }
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setPageTurnMode(int i) {
        ReaderLog.op("当前翻页模式是: %d, 更新翻页模式: %d.", Integer.valueOf(this.d), Integer.valueOf(i));
        if (this.d != i) {
            if (i != 5) {
                setOriginalPageTurnMode(i);
            }
            int i2 = this.d;
            this.d = i;
            ReaderClient readerClient = this.client;
            if (readerClient != null) {
                readerClient.getConfigObservable().onPageTurnModeChanged(i2, i);
            }
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public void setTheme(int i) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        if (i != 5) {
            editorEdit.putInt("reader_lib_reader_day_theme", i);
        }
        int theme = getTheme();
        ReaderLog.op("当前主题是: %d, 更新主题是: %d.", Integer.valueOf(theme), Integer.valueOf(i));
        if (theme != i) {
            editorEdit.putInt("reader_lib_theme", i).apply();
            ReaderClient readerClient = this.client;
            if (readerClient != null) {
                readerClient.getConfigObservable().onThemeChanged(i);
            }
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setUseStandaloneBrightness(boolean z) {
        long j;
        if (this.e < 0) {
            LJI();
        }
        if (z) {
            j = 1;
        } else {
            j = 0;
        }
        this.f = j;
        this.preferences.edit().putLong("key_screen_brightness", this.e | (this.f << 8)).apply();
    }

    public DefaultReaderConfig(Context context) throws JSONException {
        Context applicationContext = context.getApplicationContext();
        this.appContext = applicationContext;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "reader_lib_config_cache", 0);
        this.preferences = sharedPreferences;
        this.c = sharedPreferences.getInt("reader_lib_key_line_spacing_mode", 1);
        this.d = sharedPreferences.getInt("reader_lib_page_turn_mode", 3);
        LJFF(IDragonParagraph.Type.TITLE);
        LJFF(IDragonParagraph.Type.PARAGRAPH);
        this.h = ReaderUtils.dp2px(applicationContext, 40);
        this.i = ReaderUtils.dp2px(applicationContext, 40);
        this.j = ReaderUtils.dp2px(applicationContext, 24);
        this.k = ReaderUtils.dp2px(applicationContext, 24);
    }

    public final void LJFF(IDragonParagraph.Type type) throws JSONException {
        SharedPreferences sharedPreferences = this.preferences;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reader_lib_key_font_style_");
        sb.append(type);
        String string = sharedPreferences.getString(StringBuilderCache.release(sb), "");
        Context context = this.appContext;
        HashMap<String, Typeface> map = ReaderUtils.LIZIZ;
        Typeface typefaceCreateFromAsset = map.get(string);
        int i = 0;
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), string);
            } catch (Exception unused) {
                ReaderLog.e("font is not found, font name = %s", string);
                if (typefaceCreateFromAsset == null) {
                }
            }
            if (typefaceCreateFromAsset != null) {
                map.put(string, typefaceCreateFromAsset);
            } else {
                i = -1;
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("status", i);
            C2214001BeF.LIZIZ("ssfont_regist_status", jSONObject, null, null);
        } catch (JSONException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (typefaceCreateFromAsset != null || (typefaceCreateFromAsset = ReaderUtils.createTypeFaceSafely(string)) != null) {
            this.typefaceMap.put(type, typefaceCreateFromAsset);
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final int getAutoPageSpeed(int i) {
        int i2;
        Context context = this.appContext;
        float paraTextSize = (int) (getParaTextSize() + (getParaTextSize() * 0.75d));
        HashMap<String, DateFormat> map = ReaderUtils.LIZ;
        int i3 = (int) ((paraTextSize / context.getResources().getDisplayMetrics().density) + 0.5f);
        if (i <= 3) {
            i2 = (i * 50025) - 16675;
        } else {
            i2 = (i * 83375) - 116725;
        }
        return Math.round((((i2 * 1.0f) * paraTextSize) * i3) / 4418424.0f);
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public void setReaderType(String str, int i) {
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reader_type");
        sb.append(str);
        editorEdit.putInt(StringBuilderCache.release(sb), i).apply();
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setFontStyle(Typeface typeface, String str) {
        if (typeface == null) {
            return;
        }
        this.typefaceMap.put(IDragonParagraph.Type.TITLE, typeface);
        this.typefaceMap.put(IDragonParagraph.Type.PARAGRAPH, typeface);
        this.preferences.edit().putString("reader_lib_font_name", str).apply();
        ReaderClient readerClient = this.client;
        if (readerClient != null) {
            readerClient.getConfigObservable().onFontStyleChanged(str);
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setFontStyle(String str, String str2) throws JSONException {
        ReaderLog.i("fontFilePath = %s, fontName = %s.", str, str2);
        Typeface typefaceCreateTypeFaceSafely = ReaderUtils.createTypeFaceSafely(str);
        this.typefaceMap.put(IDragonParagraph.Type.TITLE, typefaceCreateTypeFaceSafely);
        this.typefaceMap.put(IDragonParagraph.Type.PARAGRAPH, typefaceCreateTypeFaceSafely);
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reader_lib_key_font_style_");
        sb.append(TextType.TITLE);
        SharedPreferences.Editor editorPutString = editorEdit.putString(StringBuilderCache.release(sb), str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reader_lib_key_font_style_");
        sb2.append(TextType.PARAGRAPH);
        editorPutString.putString(StringBuilderCache.release(sb2), str).putString("reader_lib_font_name", str2).apply();
        ReaderClient readerClient = this.client;
        if (readerClient != null) {
            readerClient.getConfigObservable().onFontStyleChanged(str2);
        }
    }

    @Override // com.dragon.reader.lib.interfaces.IReaderConfig
    public final void setFontStyle(IDragonParagraph.Type type, String str, String str2) {
        ReaderLog.i("fontFilePath = %s, fontName = %s, textType = %d.", str, str2, type);
        this.typefaceMap.put(type, ReaderUtils.createTypeFaceSafely(str));
        SharedPreferences.Editor editorEdit = this.preferences.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reader_lib_key_font_style_");
        sb.append(type);
        editorEdit.putString(StringBuilderCache.release(sb), str).putString("reader_lib_font_name", str2).apply();
        ReaderClient readerClient = this.client;
        if (readerClient != null) {
            readerClient.getConfigObservable().onFontStyleChanged(str2);
        }
    }
}
