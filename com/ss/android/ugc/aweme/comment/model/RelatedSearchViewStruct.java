package com.ss.android.ugc.aweme.comment.model;

import com.ss.ugc.aweme.SuggestOneWord;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class RelatedSearchViewStruct {
    public static final Companion Companion = new Companion();
    public Integer bgColor;
    public String content;
    public float cornerRadius;
    public float drawablePadding;
    public String eventType;
    public JSONObject extraInfoJson;
    public String imprId;
    public String info;
    public boolean isJumpedSearchResultPage;
    public Integer leftResId;
    public float leftResSize;
    public Integer multiIntention;
    public int[] paddingArray;
    public float rightResHeight;
    public Integer rightResId;
    public Integer rightResTint;
    public float rightResWidth;
    public List<SuggestOneWord> suggestWords;
    public boolean textBold;
    public Integer textColor;
    public float textSize;
    public String type;
    public String wordId;
    public int wordPosition;

    public static final class Companion {
    }

    public RelatedSearchViewStruct() {
        throw null;
    }

    public final Integer LIZ() {
        return this.bgColor;
    }

    public final String LIZIZ() {
        return this.content;
    }

    public final float LIZJ() {
        return this.cornerRadius;
    }

    public final float LIZLLL() {
        return this.drawablePadding;
    }

    public final String LJ() {
        return this.eventType;
    }

    public final JSONObject LJFF() {
        return this.extraInfoJson;
    }

    public final String LJI() {
        return this.imprId;
    }

    public final String LJII() {
        return this.info;
    }

    public final Integer LJIIIIZZ() {
        return this.leftResId;
    }

    public final float LJIIIZ() {
        return this.leftResSize;
    }

    public final Integer LJIIJ() {
        return this.multiIntention;
    }

    public final int[] LJIIJJI() {
        return this.paddingArray;
    }

    public final float LJIIL() {
        return this.rightResHeight;
    }

    public final Integer LJIILIIL() {
        return this.rightResId;
    }

    public final Integer LJIILJJIL() {
        return this.rightResTint;
    }

    public final float LJIILL() {
        return this.rightResWidth;
    }

    public final List<SuggestOneWord> LJIILLIIL() {
        return this.suggestWords;
    }

    public final boolean LJIIZILJ() {
        return this.textBold;
    }

    public final Integer LJIJ() {
        return this.textColor;
    }

    public final float LJIJI() {
        return this.textSize;
    }

    public final String LJIJJ() {
        return this.type;
    }

    public final String LJIJJLI() {
        return this.wordId;
    }

    public final int LJIL() {
        return this.wordPosition;
    }

    public final boolean LJJ() {
        return this.isJumpedSearchResultPage;
    }

    public final void LJJI(String str) {
        this.content = str;
    }

    public final void LJJIFFI(String str) {
        this.eventType = str;
    }

    public final void LJJII(String str) {
        this.imprId = str;
    }

    public final void LJJIII(boolean z) {
        this.isJumpedSearchResultPage = z;
    }

    public final void LJJIIJ(Integer num) {
        this.multiIntention = num;
    }

    public final void LJJIIJZLJL(int i) {
        this.wordPosition = i;
    }

    public RelatedSearchViewStruct(String type, Integer num, float f, float f2, Integer num2, String str, float f3, Integer num3, int[] paddingArray, float f4, String str2, String str3, JSONObject jSONObject, List list, int i) {
        Integer num4;
        Integer num5 = num2;
        float f5 = f4;
        List list2 = list;
        JSONObject jSONObject2 = jSONObject;
        String str4 = str3;
        String str5 = str2;
        type = (i & 1) != 0 ? MiPushMessage.KEY_CONTENT : type;
        num5 = (i & 64) != 0 ? null : num5;
        f5 = (i & 16384) != 0 ? 0.0f : f5;
        str5 = (32768 & i) != 0 ? null : str5;
        str4 = (65536 & i) != 0 ? null : str4;
        jSONObject2 = (131072 & i) != 0 ? null : jSONObject2;
        if ((524288 & i) != 0) {
            num4 = 0;
        } else {
            num4 = null;
        }
        list2 = (i & 1048576) != 0 ? null : list2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(paddingArray, "paddingArray");
        this.type = type;
        this.leftResId = null;
        this.leftResSize = 0.0f;
        this.rightResId = num;
        this.rightResWidth = f;
        this.rightResHeight = f2;
        this.rightResTint = num5;
        this.content = str;
        this.bgColor = null;
        this.drawablePadding = f3;
        this.textSize = 15.0f;
        this.textColor = num3;
        this.textBold = false;
        this.paddingArray = paddingArray;
        this.cornerRadius = f5;
        this.wordId = str5;
        this.info = str4;
        this.extraInfoJson = jSONObject2;
        this.imprId = null;
        this.multiIntention = num4;
        this.suggestWords = list2;
        this.isJumpedSearchResultPage = false;
        this.wordPosition = 0;
        this.eventType = null;
    }
}
