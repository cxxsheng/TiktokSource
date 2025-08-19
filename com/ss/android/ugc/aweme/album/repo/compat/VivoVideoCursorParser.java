package com.ss.android.ugc.aweme.album.repo.compat;

import X.C1868270ybm;
import X.InterfaceC567600M7v;
import X.InterfaceC568000M9j;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultVideoCursorParser;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class VivoVideoCursorParser extends DefaultVideoCursorParser {
    public final Lazy LJJ;

    @Override // com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultVideoCursorParser, com.bytedance.creativex.mediaimport.repository.internal.cursor.AbstractMediaCursorParser
    public final /* bridge */ /* synthetic */ Object LJI(long j, String str) {
        return LJI(j, str);
    }

    @Override // com.bytedance.creativex.mediaimport.repository.internal.cursor.DefaultVideoCursorParser
    /* renamed from: LJII */
    public final InterfaceC568000M9j LJI(long j, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (((Number) this.LJJ.getValue()).intValue() < 0) {
            return super.LJI(j, path);
        }
        try {
            String string = LIZLLL().getString(((Number) this.LJJ.getValue()).intValue());
            if (LIZLLL().getInt(((Number) this.LJJ.getValue()).intValue()) > 0 || !TextUtils.isEmpty(string)) {
                C1868270ybm.LIZJ.LIZLLL("live_photo");
                return null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.al.rep3.com10.viv4", "padact3", "java/lang/Throwable", ProfileManager.VERSION);
            C1868270ybm.LIZJ.LJI("live_photo", th);
        }
        return super.LJI(j, path);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VivoVideoCursorParser(boolean z, boolean z2, InterfaceC567600M7v<InterfaceC568000M9j> cursorParseFilter) {
        super(z, z2, cursorParseFilter);
        Intrinsics.checkNotNullParameter(cursorParseFilter, "cursorParseFilter");
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS841S0100000_10(this, 111));
    }
}
