package com.ss.android.ugc.aweme.sticker.vote;

import X.C1065503zO;
import X.C1324370kSW;
import X.C1HGI;
import X.C287680B9f;
import X.InterfaceC1324410kSa;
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
    public static final C1324370kSW Companion = new C1324370kSW();
    public C287680B9f adapter;
    public Aweme aweme;
    public InterfaceC1324410kSa dismissListener;
    public String enterFrom;
    public long initialSelectedOptionId = -1;
    public ImageView ivClose;
    public View rootView;
    public TabLayout tabLayout;
    public DmtTextView tvTitle;
    public PrivateViewPager viewPager;
    public VoteStruct voteData;

    @JvmStatic
    public static final VoteBottomSheetDialogFragment newInstance(VoteStruct voteStruct, Aweme aweme, String str, Long l) {
        Companion.getClass();
        return C1324370kSW.LIZ(voteStruct, aweme, str, l);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sticker/vote/VoteBottomSheetDialogFragment";
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "VoteBottomSheetDialogFragment";
    }

    public final InterfaceC1324410kSa getDismissListener() {
        return this.dismissListener;
    }

    public final void setDismissListener(InterfaceC1324410kSa interfaceC1324410kSa) {
        this.dismissListener = interfaceC1324410kSa;
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        InterfaceC1324410kSa interfaceC1324410kSa = this.dismissListener;
        if (interfaceC1324410kSa != null) {
            interfaceC1324410kSa.onDismiss();
        }
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.sticker.infoSticker.interact.consume.dialog.ViewPagerBottomSheetDialogFragment, com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0kSX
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
                C1065503zO c1065503zO = new C1065503zO(context, z);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1065503zO, new TableLayout.LayoutParams(-1, -1));
                c1065503zO.setPadding(0, 0, 0, 0);
                TabLayout tabLayout2 = this.tabLayout;
                if (tabLayout2 != null && (tabAt = tabLayout2.getTabAt(i2)) != null) {
                    tabAt.setCustomView(c1065503zO);
                }
                String optionText = optionsBean.getOptionText();
                if (optionText == null) {
                    optionText = "";
                }
                long voteCount = optionsBean.getVoteCount();
                DmtTextView dmtTextView = c1065503zO.b;
                if (dmtTextView != null) {
                    dmtTextView.setText(optionText);
                }
                DmtTextView dmtTextView2 = c1065503zO.a;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(C1HGI.LIZ(voteCount));
                }
                if (i2 != i) {
                    z2 = false;
                }
                c1065503zO.setSelect(z2);
                i2 = i3;
            }
        }
        TabLayout tabLayout3 = this.tabLayout;
        Intrinsics.checkNotNull(tabLayout3);
        tabLayout3.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.0kSZ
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
                C1065503zO c1065503zO2 = (C1065503zO) customView;
                if (c1065503zO2 != null) {
                    c1065503zO2.setSelect(true);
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
                C1065503zO c1065503zO2 = (C1065503zO) customView;
                if (c1065503zO2 != null) {
                    c1065503zO2.setSelect(false);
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.vot2.vot", "s", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x01a8  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View onCreateView(android.view.LayoutInflater r15, android.view.ViewGroup r16, android.os.Bundle r17) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.vote.VoteBottomSheetDialogFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
