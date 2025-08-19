package com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.view;

import X.C1065403zN;
import X.C1324350kSU;
import X.C1HGI;
import X.C287690B9g;
import X.InterfaceC1324310kSQ;
import X.InterfaceC1324360kSV;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TableLayout;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
import com.ss.android.ugc.aweme.sticker.data.VoteStruct;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class VoteBottomSheetDialogFragment extends ViewPagerBottomSheetDialogFragment {
    public static final C1324350kSU Companion = new Object() { // from class: X.0kSU
    };
    public C287690B9g adapter;
    public Aweme aweme;
    public InterfaceC1324360kSV dismissListener;
    public String enterFrom;
    public InterfaceC1324310kSQ iVoteDetailSaveData;
    public long initialSelectedOptionId = -1;
    public ImageView ivClose;
    public View rootView;
    public TabLayout tabLayout;
    public DmtTextView tvTitle;
    public PrivateViewPager viewPager;
    public VoteStruct voteData;

    public final InterfaceC1324360kSV getDismissListener() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/infoSticker/interact/consume/view/VoteBottomSheetDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VoteBottomSheetDialogFragment";
    }

    public final void setDismissListener(InterfaceC1324360kSV interfaceC1324360kSV) {
    }

    public final InterfaceC1324310kSQ getIVoteDetailSaveData() {
        return this.iVoteDetailSaveData;
    }

    public final void setIVoteDetailSaveData(InterfaceC1324310kSQ interfaceC1324310kSQ) {
        this.iVoteDetailSaveData = interfaceC1324310kSQ;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kSS
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                C1228390hxi.LIZ(this.a.viewPager);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        Serializable serializable2;
        Aweme aweme;
        long j;
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12091a);
        Bundle arguments = getArguments();
        String string = null;
        if (arguments != null) {
            serializable = arguments.getSerializable("key_vote");
        } else {
            serializable = null;
        }
        this.voteData = (VoteStruct) serializable;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            serializable2 = arguments2.getSerializable("aweme");
        } else {
            serializable2 = null;
        }
        if (serializable2 instanceof Aweme) {
            aweme = (Aweme) serializable2;
        } else {
            aweme = null;
        }
        this.aweme = aweme;
        Bundle arguments3 = getArguments();
        if (arguments3 != null) {
            string = arguments3.getString("enter_from");
        }
        this.enterFrom = string;
        Bundle arguments4 = getArguments();
        if (arguments4 != null) {
            j = arguments4.getLong("initial_option_id");
        } else {
            j = -1;
        }
        this.initialSelectedOptionId = j;
    }

    public final void setupTabLayout(int i) {
        List<OptionsBean> options;
        int size;
        boolean z;
        TabLayout.Tab tabAt;
        List<OptionsBean> options2;
        if (getContext() == null) {
            return;
        }
        TabLayout tabLayout = this.tabLayout;
        if (tabLayout != null) {
            tabLayout.setupWithViewPager(this.viewPager);
        }
        VoteStruct voteStruct = this.voteData;
        if (voteStruct != null && (options = voteStruct.getOptions()) != null) {
            int i2 = 0;
            for (Object obj : options) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                OptionsBean optionsBean = (OptionsBean) obj;
                Context context = getContext();
                VoteStruct voteStruct2 = this.voteData;
                boolean z2 = true;
                if (voteStruct2 != null && (options2 = voteStruct2.getOptions()) != null) {
                    size = options2.size() - 1;
                } else {
                    size = 0;
                }
                if (i2 < size) {
                    z = true;
                } else {
                    z = false;
                }
                C1065403zN c1065403zN = new C1065403zN(context, z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1065403zN, new TableLayout.LayoutParams(-1, -1));
                c1065403zN.setPadding(0, 0, 0, 0);
                TabLayout tabLayout2 = this.tabLayout;
                if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(i2)) != null) {
                    tabAt.setCustomView(c1065403zN);
                }
                String optionText = optionsBean.getOptionText();
                if (optionText == null) {
                    optionText = "";
                }
                long voteCount = optionsBean.getVoteCount();
                DmtTextView dmtTextView = c1065403zN.b;
                if (dmtTextView != null) {
                    dmtTextView.setText(optionText);
                }
                DmtTextView dmtTextView2 = c1065403zN.a;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(C1HGI.LIZ(voteCount));
                }
                if (i2 != i) {
                    z2 = false;
                }
                c1065403zN.setSelect(z2);
                i2 = i3;
            }
        }
        TabLayout tabLayout3 = this.tabLayout;
        Intrinsics.checkNotNull(tabLayout3);
        tabLayout3.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0kST
            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabReselected(TabLayout.Tab tab) {
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabSelected(TabLayout.Tab tab) {
                View customView;
                if (tab != null) {
                    customView = tab.getCustomView();
                } else {
                    customView = null;
                }
                C1065403zN c1065403zN2 = (C1065403zN) customView;
                if (c1065403zN2 != null) {
                    c1065403zN2.setSelect(true);
                }
            }

            @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
            public final void onTabUnselected(TabLayout.Tab tab) {
                View customView;
                if (tab != null) {
                    customView = tab.getCustomView();
                } else {
                    customView = null;
                }
                C1065403zN c1065403zN2 = (C1065403zN) customView;
                if (c1065403zN2 != null) {
                    c1065403zN2.setSelect(false);
                }
            }
        });
        TabLayout tabLayout4 = this.tabLayout;
        Intrinsics.checkNotNull(tabLayout4);
        tabLayout4.setSelectedTabIndicatorHeight(0);
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(FragmentManager manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.show(manager, str);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.inf2.int3.con9.v.vot", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01ac  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r15, android.view.ViewGroup r16, android.os.Bundle r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.infoSticker.interact.consume.view.VoteBottomSheetDialogFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @JvmStatic
    public static final VoteBottomSheetDialogFragment newInstance(VoteStruct voteStruct, Aweme aweme, String str, Long l) {
        List<OptionsBean> options;
        long jLongValue;
        Companion.getClass();
        if (voteStruct != null && (options = voteStruct.getOptions()) != null && options.size() >= 2) {
            VoteBottomSheetDialogFragment voteBottomSheetDialogFragment = new VoteBottomSheetDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_vote", voteStruct);
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            bundle.putLong("initial_option_id", jLongValue);
            bundle.putSerializable("aweme", aweme);
            bundle.putString("enter_from", str);
            voteBottomSheetDialogFragment.setArguments(bundle);
            return voteBottomSheetDialogFragment;
        }
        return null;
    }
}
