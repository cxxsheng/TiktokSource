package com.ss.android.ugc.aweme.dsp.common.arch.page;

import X.C2189271AfS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaPage;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaSubPage;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class Page implements Serializable {
    public final int id;
    public final MiniLunaPage page;
    public final MiniLunaSceneName scene;
    public MiniLunaSubPage subPage;
    public final String tag;
    public static final C2189271AfS Companion = new Object() { // from class: X.1AfS
    };
    public static final AtomicInteger idInc = new AtomicInteger();
    public static final Page Null = new Page(null, null, null);

    public final Page copy(MiniLunaSceneName miniLunaSceneName, MiniLunaPage miniLunaPage, MiniLunaSubPage miniLunaSubPage) {
        return new Page(miniLunaSceneName, miniLunaPage, miniLunaSubPage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Page)) {
            return false;
        }
        Page page = (Page) obj;
        return Intrinsics.areEqual(this.scene, page.scene) && Intrinsics.areEqual(this.page, page.page) && Intrinsics.areEqual(this.subPage, page.subPage);
    }

    public int hashCode() {
        MiniLunaSceneName miniLunaSceneName = this.scene;
        int iHashCode = (miniLunaSceneName == null ? 0 : miniLunaSceneName.hashCode()) * 31;
        MiniLunaPage miniLunaPage = this.page;
        int iHashCode2 = (iHashCode + (miniLunaPage == null ? 0 : miniLunaPage.hashCode())) * 31;
        MiniLunaSubPage miniLunaSubPage = this.subPage;
        return iHashCode2 + (miniLunaSubPage != null ? miniLunaSubPage.hashCode() : 0);
    }

    public final MiniLunaPage getPage() {
        return this.page;
    }

    public final MiniLunaSceneName getScene() {
        return this.scene;
    }

    public final MiniLunaSubPage getSubPage() {
        return this.subPage;
    }

    public String toString() {
        return this.tag;
    }

    public Page() {
        this(null, null, null);
    }

    public final void setSubPage(MiniLunaSubPage miniLunaSubPage) {
        this.subPage = miniLunaSubPage;
    }

    public Page(MiniLunaSceneName miniLunaSceneName, MiniLunaPage miniLunaPage, MiniLunaSubPage miniLunaSubPage) {
        String sceneName;
        String page;
        this.scene = miniLunaSceneName;
        this.page = miniLunaPage;
        this.subPage = miniLunaSubPage;
        int iAddAndGet = idInc.addAndGet(1);
        this.id = iAddAndGet;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene_");
        if (miniLunaSceneName != null) {
            sceneName = miniLunaSceneName.getSceneName();
        } else {
            sceneName = null;
        }
        sb.append(sceneName);
        sb.append("_page_");
        if (miniLunaPage != null) {
            page = miniLunaPage.getPage();
        } else {
            page = null;
        }
        sb.append(page);
        sb.append("_subpage_");
        MiniLunaSubPage miniLunaSubPage2 = this.subPage;
        sb.append(miniLunaSubPage2 != null ? miniLunaSubPage2.getPage() : null);
        sb.append('_');
        sb.append(iAddAndGet);
        this.tag = StringBuilderCache.release(sb);
    }
}
