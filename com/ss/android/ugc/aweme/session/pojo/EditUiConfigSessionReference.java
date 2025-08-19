package com.ss.android.ugc.aweme.session.pojo;

import X.C1279270jHm;
import X.InterfaceC732140Sgz;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.familiar.EditNextBtnConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishBtnConfig;
import com.ss.android.ugc.aweme.familiar.QuickPublishSchoolCircleBtnConfig;
import com.ss.android.ugc.aweme.familiar.SaveBtnConfig;
import com.ss.android.ugc.aweme.familiar.ShareBtnConfig;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes50.dex */
public interface EditUiConfigSessionReference {
    EditUiConfigSession dataSnapshot();

    EditUiConfigSession dataSnapshot(String str);

    List<String> getAllowList();

    Boolean getAutoFold();

    List<String> getBlockList();

    boolean getDisableBegForStayDialog();

    ArrayList<Integer> getDisableToolbarList();

    boolean getDropDraftOnExit();

    boolean getEnableMusicSelection();

    EditNextBtnConfig getNextBtnConfig();

    QuickPublishBtnConfig getQuickPublishBtnConfig();

    QuickPublishSchoolCircleBtnConfig getQuickPublishSchoolCircleBtnConfig();

    SaveBtnConfig getSaveBtnConfig();

    String getSessionId();

    ShareBtnConfig getShareBtnConfig();

    void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz);

    void setAllowList(List<String> list);

    void setAutoFold(Boolean bool);

    void setBlockList(List<String> list);

    void setDisableBegForStayDialog(boolean z);

    void setDisableToolbarList(ArrayList<Integer> arrayList);

    void setDropDraftOnExit(boolean z);

    void setEnableMusicSelection(boolean z);

    void setNextBtnConfig(EditNextBtnConfig editNextBtnConfig);

    void setQuickPublishBtnConfig(QuickPublishBtnConfig quickPublishBtnConfig);

    void setQuickPublishSchoolCircleBtnConfig(QuickPublishSchoolCircleBtnConfig quickPublishSchoolCircleBtnConfig);

    void setSaveBtnConfig(SaveBtnConfig saveBtnConfig);

    void setSessionId(String str);

    void setShareBtnConfig(ShareBtnConfig shareBtnConfig);

    public class Delegate implements EditUiConfigSessionReference {
        public EditUiConfigSession model;
        public C1279270jHm session;

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public EditUiConfigSession dataSnapshot() {
            C1279270jHm c1279270jHm = this.session;
            return (EditUiConfigSession) c1279270jHm.LIZ(this.model, c1279270jHm.LJI);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public List<String> getAllowList() {
            return (List) this.session.LIZJ("allowList", this.model.getAllowList(), new TypeToken<List<String>>() { // from class: X.08B7
            }.getType());
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public Boolean getAutoFold() {
            return (Boolean) this.session.LIZIZ(Boolean.class, this.model.getAutoFold(), "autoFold");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public List<String> getBlockList() {
            return (List) this.session.LIZJ("blockList", this.model.getBlockList(), new TypeToken<List<String>>() { // from class: X.08B9
            }.getType());
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public boolean getDisableBegForStayDialog() {
            return ((Boolean) this.session.LIZIZ(Boolean.TYPE, Boolean.valueOf(this.model.getDisableBegForStayDialog()), "disableBegForStayDialog")).booleanValue();
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public ArrayList<Integer> getDisableToolbarList() {
            return (ArrayList) this.session.LIZJ("disableToolbarList", this.model.getDisableToolbarList(), new TypeToken<ArrayList<Integer>>() { // from class: X.08B8
            }.getType());
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public boolean getDropDraftOnExit() {
            return ((Boolean) this.session.LIZIZ(Boolean.TYPE, Boolean.valueOf(this.model.getDropDraftOnExit()), "dropDraftOnExit")).booleanValue();
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public boolean getEnableMusicSelection() {
            return ((Boolean) this.session.LIZIZ(Boolean.TYPE, Boolean.valueOf(this.model.getEnableMusicSelection()), "enableMusicSelection")).booleanValue();
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public EditNextBtnConfig getNextBtnConfig() {
            return (EditNextBtnConfig) this.session.LIZIZ(EditNextBtnConfig.class, this.model.getNextBtnConfig(), "nextBtnConfig");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public QuickPublishBtnConfig getQuickPublishBtnConfig() {
            return (QuickPublishBtnConfig) this.session.LIZIZ(QuickPublishBtnConfig.class, this.model.getQuickPublishBtnConfig(), "quickPublishBtnConfig");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public QuickPublishSchoolCircleBtnConfig getQuickPublishSchoolCircleBtnConfig() {
            return (QuickPublishSchoolCircleBtnConfig) this.session.LIZIZ(QuickPublishSchoolCircleBtnConfig.class, this.model.getQuickPublishSchoolCircleBtnConfig(), "quickPublishSchoolCircleBtnConfig");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public SaveBtnConfig getSaveBtnConfig() {
            return (SaveBtnConfig) this.session.LIZIZ(SaveBtnConfig.class, this.model.getSaveBtnConfig(), "saveBtnConfig");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public String getSessionId() {
            return (String) this.session.LIZIZ(String.class, this.model.getSessionId(), "sessionId");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public ShareBtnConfig getShareBtnConfig() {
            return (ShareBtnConfig) this.session.LIZIZ(ShareBtnConfig.class, this.model.getShareBtnConfig(), "shareBtnConfig");
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void runTransaction(InterfaceC732140Sgz interfaceC732140Sgz) {
            this.session.LIZLLL(this.model);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public EditUiConfigSession dataSnapshot(String str) {
            return (EditUiConfigSession) this.session.LIZ(this.model, str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setAllowList(List<String> list) {
            this.session.LJ(list, "allowList");
            this.model.setAllowList(list);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setAutoFold(Boolean bool) {
            this.session.LJ(bool, "autoFold");
            this.model.setAutoFold(bool);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setBlockList(List<String> list) {
            this.session.LJ(list, "blockList");
            this.model.setBlockList(list);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setDisableToolbarList(ArrayList<Integer> arrayList) {
            this.session.LJ(arrayList, "disableToolbarList");
            this.model.setDisableToolbarList(arrayList);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setNextBtnConfig(EditNextBtnConfig editNextBtnConfig) {
            this.session.LJ(editNextBtnConfig, "nextBtnConfig");
            this.model.setNextBtnConfig(editNextBtnConfig);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setQuickPublishBtnConfig(QuickPublishBtnConfig quickPublishBtnConfig) {
            this.session.LJ(quickPublishBtnConfig, "quickPublishBtnConfig");
            this.model.setQuickPublishBtnConfig(quickPublishBtnConfig);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setQuickPublishSchoolCircleBtnConfig(QuickPublishSchoolCircleBtnConfig quickPublishSchoolCircleBtnConfig) {
            this.session.LJ(quickPublishSchoolCircleBtnConfig, "quickPublishSchoolCircleBtnConfig");
            this.model.setQuickPublishSchoolCircleBtnConfig(quickPublishSchoolCircleBtnConfig);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setSaveBtnConfig(SaveBtnConfig saveBtnConfig) {
            this.session.LJ(saveBtnConfig, "saveBtnConfig");
            this.model.setSaveBtnConfig(saveBtnConfig);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setSessionId(String str) {
            this.session.LJ(str, "sessionId");
            this.model.setSessionId(str);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setShareBtnConfig(ShareBtnConfig shareBtnConfig) {
            this.session.LJ(shareBtnConfig, "shareBtnConfig");
            this.model.setShareBtnConfig(shareBtnConfig);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setDisableBegForStayDialog(boolean z) {
            this.session.LJ(Boolean.valueOf(z), "disableBegForStayDialog");
            this.model.setDisableBegForStayDialog(z);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setDropDraftOnExit(boolean z) {
            this.session.LJ(Boolean.valueOf(z), "dropDraftOnExit");
            this.model.setDropDraftOnExit(z);
        }

        @Override // com.ss.android.ugc.aweme.session.pojo.EditUiConfigSessionReference
        public void setEnableMusicSelection(boolean z) {
            this.session.LJ(Boolean.valueOf(z), "enableMusicSelection");
            this.model.setEnableMusicSelection(z);
        }

        public Delegate(EditUiConfigSession editUiConfigSession, C1279270jHm c1279270jHm) {
            this.model = editUiConfigSession;
            this.session = c1279270jHm;
        }
    }
}
