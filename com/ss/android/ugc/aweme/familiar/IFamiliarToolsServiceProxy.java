package com.ss.android.ugc.aweme.familiar;

import X.C0RID;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.widget.FamiliarBottomListDialog;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public interface IFamiliarToolsServiceProxy {
    boolean LIZ();

    DialogFragment LIZIZ(FragmentManager fragmentManager, String str, String str2, Function0 function0, Function0 function02);

    int LIZJ();

    void LIZLLL();

    boolean LJ();

    void LJFF();

    void LJI();

    DialogFragment LJII(FragmentManager fragmentManager, String str, String str2, boolean z, Function0<Unit> function0, Function0<Unit> function02);

    FamiliarBottomListDialog LJIIIIZZ(FragmentActivity fragmentActivity, List list, Function1 function1, Function0 function0);

    C0RID getSocialShootSceneUtils();

    public static final class DefaultImpls {
        public static /* synthetic */ DialogFragment showInviteDialog$default(IFamiliarToolsServiceProxy iFamiliarToolsServiceProxy, FragmentManager fragmentManager, String str, String str2, boolean z, Function0 function0, Function0 function02, int i, Object obj) {
            Function0 function03 = function0;
            boolean z2 = z;
            String str3 = str2;
            if (obj == null) {
                Function0 function04 = null;
                if ((i & 4) != 0) {
                    str3 = null;
                }
                if ((i & 8) != 0) {
                    z2 = false;
                }
                if ((i & 16) != 0) {
                    function03 = null;
                }
                if ((i & 32) == 0) {
                    function04 = function02;
                }
                return iFamiliarToolsServiceProxy.LJII(fragmentManager, str, str3, z2, function03, function04);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInviteDialog");
        }

        public static /* synthetic */ DialogFragment showInviteDialogForPermission$default(IFamiliarToolsServiceProxy iFamiliarToolsServiceProxy, FragmentManager fragmentManager, String str, String str2, boolean z, Function0 function0, Function0 function02, int i, Object obj) {
            Function0 function03 = function0;
            String str3 = str2;
            if (obj == null) {
                Function0 function04 = null;
                if ((i & 4) != 0) {
                    str3 = null;
                }
                if ((i & 16) != 0) {
                    function03 = null;
                }
                if ((i & 32) == 0) {
                    function04 = function02;
                }
                return iFamiliarToolsServiceProxy.LIZIZ(fragmentManager, str, str3, function03, function04);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showInviteDialogForPermission");
        }
    }
}
