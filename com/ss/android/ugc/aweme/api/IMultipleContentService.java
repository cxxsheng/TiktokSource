package com.ss.android.ugc.aweme.api;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTabStripScrollView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes28.dex */
public interface IMultipleContentService {
    void LIZ(Bundle bundle);

    void LIZIZ(MainTabStripScrollView mainTabStripScrollView);

    Fragment LIZJ();

    DuxPopover showCollectionToast(View view, int i, int i2, String str, String str2, boolean z, String str3, String str4, Function0<Unit> function0);

    public static final class DefaultImpls {
        public static /* synthetic */ DuxPopover showCollectionToast$default(IMultipleContentService iMultipleContentService, View view, int i, int i2, String str, String str2, boolean z, String str3, String str4, Function0 function0, int i3, Object obj) {
            Function0 function02 = function0;
            String str5 = str3;
            boolean z2 = z;
            if (obj == null) {
                if ((i3 & 32) != 0) {
                    z2 = false;
                }
                String str6 = "";
                if ((i3 & 64) != 0) {
                    str5 = "";
                }
                if ((i3 & 128) == 0) {
                    str6 = str4;
                }
                if ((i3 & 256) != 0) {
                    function02 = null;
                }
                return iMultipleContentService.showCollectionToast(view, i, i2, str, str2, z2, str5, str6, function02);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCollectionToast");
        }
    }
}
