package com.ss.android.ugc.aweme.openplatform.entity;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes36.dex */
public class ClientKeyScopesResponse extends BaseResponse {
    public DataBean data;

    public static class DataBean {
        public String app_icon;
        public String app_name;
        public List<ScopesBean> scopes;

        public static class ScopesBean {
            public String desc;
            public String name;

            public String getDesc() {
                return this.desc;
            }

            public String getName() {
                return this.name;
            }

            public void setDesc(String str) {
                this.desc = str;
            }

            public void setName(String str) {
                this.name = str;
            }
        }

        public String getAppName() {
            return this.app_name;
        }

        public String getApp_icon() {
            return this.app_icon;
        }

        public List<ScopesBean> getScopes() {
            return this.scopes;
        }

        public void setAppName(String str) {
            this.app_name = str;
        }

        public void setApp_icon(String str) {
            this.app_icon = str;
        }

        public void setScopes(List<ScopesBean> list) {
            this.scopes = list;
        }
    }

    public DataBean getData() {
        return this.data;
    }

    public void setData(DataBean dataBean) {
        this.data = dataBean;
    }
}
