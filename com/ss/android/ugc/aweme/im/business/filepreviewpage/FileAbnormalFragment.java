package com.ss.android.ugc.aweme.im.business.filepreviewpage;

import X.C0L1D;
import X.C536110Kta;
import X.C536120Ktb;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FileContent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class FileAbnormalFragment extends Fragment implements SceneInterface {
    public final Lazy c;
    public final Lazy d;
    public C536110Kta e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/filepreviewpage/FileAbnormalFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FileAbnormalFragment";
    }

    public FileAbnormalFragment() {
        super(R.layout.__res_0x7f0d128c);
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 109));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 108));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtTextView dmtTextView;
        DmtTextView dmtTextView2;
        DmtTextView dmtTextView3;
        FileNameTextView fileNameTextView;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = C536120Ktb.LIZ(view);
        FileContent fileContent = (FileContent) this.c.getValue();
        C536110Kta c536110Kta = this.e;
        if (c536110Kta != null && (imageView = c536110Kta.LIZ) != null) {
            imageView.setImageResource(C0L1D.LIZJ(fileContent));
        }
        C536110Kta c536110Kta2 = this.e;
        if (c536110Kta2 != null && (fileNameTextView = c536110Kta2.LIZIZ) != null) {
            fileNameTextView.setText(fileContent.getName());
        }
        C536110Kta c536110Kta3 = this.e;
        if (c536110Kta3 != null && (dmtTextView3 = c536110Kta3.LIZJ) != null) {
            dmtTextView3.setText(C0L1D.LIZLLL(fileContent.getFileSize()));
        }
        C536110Kta c536110Kta4 = this.e;
        if (c536110Kta4 != null && (dmtTextView2 = c536110Kta4.LJ) != null) {
            dmtTextView2.setVisibility(0);
        }
        C536110Kta c536110Kta5 = this.e;
        if (c536110Kta5 != null && (dmtTextView = c536110Kta5.LJ) != null) {
            dmtTextView.setText((String) this.d.getValue());
        }
    }
}
