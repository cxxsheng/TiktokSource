package com.bytedance.android.ug.legacy.shortcut;

import X.C442030HEw;
import bolts.Task;
import com.bytedance.android.ug.legacy.shortcut.IShortcutListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes3.dex */
public final class UgShortCutHelper$checkShortcutStatusToCallback$1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ String $id;
    public final /* synthetic */ long $time;
    public final /* synthetic */ UgShortCutHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgShortCutHelper$checkShortcutStatusToCallback$1(UgShortCutHelper ugShortCutHelper, long j, String str) {
        super(1);
        this.this$0 = ugShortCutHelper;
        this.$time = j;
        this.$id = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        if (!bool.booleanValue()) {
            UgShortCutHelper ugShortCutHelper = this.this$0;
            int i = ugShortCutHelper.LJFF;
            int i2 = ugShortCutHelper.LJI;
            if (i < i2) {
                long j = 2;
                long j2 = this.$time * j;
                String str = this.$id;
                if (i < i2) {
                    long j3 = j * j2;
                    Task.delay(j3).continueWith(new C442030HEw(j3, str, new UgShortCutHelper$checkShortcutStatusToCallback$1(ugShortCutHelper, j2, str)), Task.UI_THREAD_EXECUTOR);
                    ugShortCutHelper.LJFF++;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("has not install shortcut ");
                sb.append(this.$id);
                sb.append(", callback failed");
                ALog.i("UgShortCutHelper", StringBuilderCache.release(sb));
                IShortcutListener iShortcutListener = this.this$0.LIZJ;
                if (iShortcutListener != null) {
                    iShortcutListener.onInstallResult(IShortcutListener.InstallResult.FAILED);
                }
                this.this$0.LIZJ = null;
            }
        }
        return Unit.INSTANCE;
    }
}
