package com.ss.android.ugc.aweme.im.sdk.relations.header;

import X.InterfaceC1838970xqW;
import android.graphics.Typeface;
import android.view.View;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import java.util.Map;

/* loaded from: classes31.dex */
public abstract class CommonEntrance extends EnterRelationEntrance {
    public final float SCALE_115;
    public final float SCALE_130;

    public void bindContentView(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
    }

    public Integer getAvatarResource() {
        return null;
    }

    public String getDetailNameString() {
        return null;
    }

    public Integer getNameColorInt() {
        return null;
    }

    public String getNameString() {
        return null;
    }

    public Typeface getNameTypeFace() {
        return null;
    }

    public final float getSCALE_115() {
        return this.SCALE_115;
    }

    public final float getSCALE_130() {
        return this.SCALE_130;
    }

    public CommonEntrance() {
        this(null, null);
    }

    public CommonEntrance(Map<String, String> map, String str) {
        super(map, str);
        this.SCALE_115 = 1.15f;
        this.SCALE_130 = 1.3f;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0188  */
    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View getContentView(android.content.Context r16, X.InterfaceC1838970xqW r17) {
        /*
            Method dump skipped, instructions count: 593
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.header.CommonEntrance.getContentView(android.content.Context, X.0xqW):android.view.View");
    }
}
