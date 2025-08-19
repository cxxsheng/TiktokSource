package com.ss.android.ugc.aweme.enterprise.downloadlist;

import X.C0L1E;
import X.C1389105Pa;
import Y.AComparatorS796S0100000_12;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bytedance.io.BdFile;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DownloadedFragment extends Fragment implements SceneInterface {
    public List<File> c;
    public C1389105Pa d;
    public RecyclerView e;
    public LinearLayout f;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/enterprise/downloadlist/DownloadedFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DownloadedFragment";
    }

    public final void refreshData() {
        C1389105Pa c1389105Pa;
        List<File> list;
        List<File> list2;
        C1389105Pa c1389105Pa2 = this.d;
        if (c1389105Pa2 != null && (list2 = c1389105Pa2.a) != null) {
            list2.clear();
        }
        List<File> listUV = uV();
        if (listUV != null && (c1389105Pa = this.d) != null && (list = c1389105Pa.a) != null) {
            list.addAll(listUV);
        }
        C1389105Pa c1389105Pa3 = this.d;
        if (c1389105Pa3 != null) {
            c1389105Pa3.notifyDataSetChanged();
        }
        refreshView();
    }

    public final void refreshView() {
        boolean z;
        List<File> list = this.c;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            RecyclerView recyclerView = this.e;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            LinearLayout linearLayout = this.f;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        C1389105Pa c1389105Pa = this.d;
        if (c1389105Pa != null) {
            c1389105Pa.notifyDataSetChanged();
        }
        LinearLayout linearLayout2 = this.f;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    public final List<File> uV() {
        String stringExtra;
        String stringExtra2;
        BdFile[] bdFileArrListFiles;
        Intent intent;
        Intent intent2;
        FragmentActivity activity = getActivity();
        if (activity == null || (intent2 = activity.getIntent()) == null || (stringExtra = intent2.getStringExtra("directory")) == null) {
            stringExtra = "enterprise_download";
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null || (intent = activity2.getIntent()) == null || (stringExtra2 = intent.getStringExtra("sub_directory")) == null) {
            stringExtra2 = "download";
        }
        BdFile bdFileLIZ = C0L1E.LIZ(stringExtra, stringExtra2);
        if (bdFileLIZ != null && (bdFileArrListFiles = bdFileLIZ.listFiles()) != null) {
            Arrays.sort(bdFileArrListFiles, new AComparatorS796S0100000_12((DownloadedFragment$getFileList$1$1) new Function2<BdFile, BdFile, Integer>() { // from class: com.ss.android.ugc.aweme.enterprise.downloadlist.DownloadedFragment$getFileList$1$1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Integer invoke(BdFile bdFile, BdFile bdFile2) {
                    int i;
                    if (bdFile.lastModified() - bdFile2.lastModified() > 0) {
                        i = -1;
                    } else {
                        i = 1;
                    }
                    return Integer.valueOf(i);
                }
            }, 1));
            return ArraysKt___ArraysKt.toMutableList(bdFileArrListFiles);
        }
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0fb2, viewGroup, false);
        this.e = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.recycler_view);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f83);
        List<File> listUV = uV();
        this.c = listUV;
        C1389105Pa c1389105Pa = new C1389105Pa(listUV, new ALambdaS888S0100000_4(this, 188), new ALambdaS896S0100000_12(this, 273));
        this.d = c1389105Pa;
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setAdapter(c1389105Pa);
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        refreshView();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
