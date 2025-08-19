package com.ss.android.ugc.aweme.commercialize.egg.model;

import com.ss.android.ugc.aweme.commercialize.model.EasterEggInfo;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class EasterEggPageParams implements Serializable {
    public String enterFrom;
    public String enterMethod;
    public String keyWords;
    public EasterEggInfo mEasterEggInfo;

    public EasterEggInfo getEasterEggInfo() {
        return this.mEasterEggInfo;
    }

    public String getEnterFrom() {
        return this.enterFrom;
    }

    public String getEnterMethod() {
        return this.enterMethod;
    }

    public String getKeyWords() {
        return this.keyWords;
    }

    public void setEasterEggInfo(EasterEggInfo easterEggInfo) {
        this.mEasterEggInfo = easterEggInfo;
    }

    public void setEnterFrom(String str) {
        this.enterFrom = str;
    }

    public void setEnterMethod(String str) {
        this.enterMethod = str;
    }

    public void setKeyWords(String str) {
        this.keyWords = str;
    }
}
