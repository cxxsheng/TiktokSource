package com.ss.android.ugc.aweme.debug.tag.global.open;

import X.C2402201Iu7;

/* loaded from: classes50.dex */
public final class LegacyAbilityTag extends C2402201Iu7 {
    @Override // X.C2402201Iu7, com.ss.android.ugc.aweme.debug.tag.base.LocalTestTag
    public final String getDescription() {
        return "一些遗留的无法确认是否默认开启的测试代码，大多为二方库 Debug 值注入，无法确认影响面，暂时先以这个 Tag 标注，默认开启，后续推进相关负责人改造";
    }

    @Override // X.C2402201Iu7, com.ss.android.ugc.aweme.debug.tag.base.LocalTestTag
    public final String getOwner() {
        return "dongchen.zoyp@bytedance.com";
    }
}
