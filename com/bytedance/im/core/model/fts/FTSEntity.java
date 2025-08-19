package com.bytedance.im.core.model.fts;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class FTSEntity {
    public String LIZ;
    public int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public String LJII;

    public String getConversationId() {
        return this.LIZJ;
    }

    public String getEntityId() {
        return this.LJFF;
    }

    public String getExtra() {
        return this.LJII;
    }

    public String getMessageUuid() {
        return this.LIZLLL;
    }

    public String getSearchContent() {
        return this.LJI;
    }

    public int getType() {
        return this.LIZIZ;
    }

    public String getUserId() {
        return this.LJ;
    }

    public String getCombinedKey() {
        if (TextUtils.isEmpty(this.LIZ)) {
            StringBuilder sb = new StringBuilder();
            if (!TextUtils.isEmpty(this.LIZJ)) {
                sb.append(this.LIZJ);
                sb.append("|");
            }
            if (!TextUtils.isEmpty(this.LIZLLL)) {
                sb.append(this.LIZLLL);
                sb.append("|");
            }
            if (!TextUtils.isEmpty(this.LJ)) {
                sb.append(this.LJ);
                sb.append("|");
            }
            if (!TextUtils.isEmpty(this.LJFF)) {
                sb.append(this.LJFF);
                sb.append("|");
            }
            sb.append(this.LIZIZ);
            this.LIZ = sb.toString();
        }
        return this.LIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FTSEntity {combinedKey is ");
        sb.append(this.LIZ);
        sb.append(" , type is ");
        sb.append(this.LIZIZ);
        sb.append(" , conversationId is ");
        sb.append(this.LIZJ);
        sb.append(" , messageUuid is ");
        sb.append(this.LIZLLL);
        sb.append(" , userId is ");
        sb.append(this.LJ);
        sb.append(" , entityId is ");
        sb.append(this.LJFF);
        sb.append(" , searchContent is ");
        sb.append(this.LJI);
        sb.append(" , extra is ");
        sb.append(this.LJII);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public void setCombinedKey(String str) {
        this.LIZ = str;
    }

    public void setConversationId(String str) {
        this.LIZJ = str;
    }

    public void setEntityId(String str) {
        this.LJFF = str;
    }

    public void setExtra(String str) {
        this.LJII = str;
    }

    public void setMessageUuid(String str) {
        this.LIZLLL = str;
    }

    public void setSearchContent(String str) {
        this.LJI = str;
    }

    public void setType(int i) {
        this.LIZIZ = i;
    }

    public void setUserId(String str) {
        this.LJ = str;
    }
}
